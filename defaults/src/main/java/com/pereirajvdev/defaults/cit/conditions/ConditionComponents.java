package com.pereirajvdev.defaults.cit.conditions;

import net.minecraft.component.ComponentType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import com.pereirajvdev.PereiraCIT;
import com.pereirajvdev.api.CITConditionContainer;
import com.pereirajvdev.cit.CITCondition;
import com.pereirajvdev.cit.CITContext;
import com.pereirajvdev.cit.CITParsingException;
import com.pereirajvdev.defaults.compat.LegacyNbtUtils;
import com.pereirajvdev.pack.format.PropertyGroup;
import com.pereirajvdev.pack.format.PropertyKey;
import com.pereirajvdev.pack.format.PropertyValue;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConditionComponents extends CITCondition {
    public static final CITConditionContainer<ConditionComponents> CONTAINER = new CITConditionContainer<>(ConditionComponents.class, ConditionComponents::new,
            "components", "component", "nbt");

    private ComponentType<?> componentType;
    private String componentMetadata;
    private String matchValue;
    private String sourceDescriptor;

    private static final Set<String> REPORTED_INCOMPATIBLE = ConcurrentHashMap.newKeySet();

    private ConditionNBT fallbackNBTCheck;
    private ConditionNBT legacyNbtCheck;

    @Override
    public void load(PropertyKey key, PropertyValue value, PropertyGroup properties) throws CITParsingException {
        String metadata = value.keyMetadata();
        if (key.path().equals("nbt")) {
            if (metadata == null || metadata.isEmpty()) {
                throw new CITParsingException("Missing nbt path", properties, value.position());
            }
            String[] nbtPath = metadata.split("\\.");
            for (String s : nbtPath) {
                if (s.isEmpty()) {
                    throw new CITParsingException("Path segment cannot be empty", properties, value.position());
                }
            }
            this.legacyNbtCheck = new ConditionNBT();
            this.legacyNbtCheck.loadNbtCondition(value, properties, nbtPath, value.value());
            return;
        }

        metadata = LegacyNbtUtils.normalizeComponentPath(metadata);
        if (metadata == null || metadata.isBlank()) {
            throw new CITParsingException("Missing component path", properties, value.position());
        }

        String componentId = metadata.split("\\.")[0];

        if ((this.componentType = Registries.DATA_COMPONENT_TYPE.get(Identifier.tryParse(componentId))) == null)
            throw new CITParsingException("Unknown component type \"" + componentId + "\"", properties, value.position());

        metadata = metadata.substring(componentId.length());
        if (metadata.startsWith("."))
            metadata = metadata.substring(1);
        this.componentMetadata = metadata;

        this.matchValue = value.value();
        this.sourceDescriptor = properties.messageWithDescriptorOf("component comparison", value.position());

        this.fallbackNBTCheck = new ConditionNBT();
        String[] metadataNbtPath = metadata.split("\\.");
        if (metadataNbtPath.length == 1 && metadataNbtPath[0].isEmpty())
            metadataNbtPath = new String[0];
        this.fallbackNBTCheck.loadNbtCondition(value, properties, metadataNbtPath, this.matchValue);
    }

    @Override
    public boolean test(CITContext context) {
        if (legacyNbtCheck != null) {
            NbtCompound root = LegacyNbtUtils.readFullStackNbt(context.stack, context.world);
            if (root == null) {
                return false;
            }
            if (legacyNbtCheck.testPath(root, 0, context)) {
                return true;
            }
            NbtCompound customData = LegacyNbtUtils.extractCustomData(root);
            if (customData != null && legacyNbtCheck.testPath(customData, 0, context)) {
                return true;
            }
            NbtCompound tag = LegacyNbtUtils.extractTag(root);
            return tag != null && legacyNbtCheck.testPath(tag, 0, context);
        }

        Object stackComponent = context.stack.getComponents().get(this.componentType);
        if (stackComponent != null) {
            if (stackComponent instanceof Text text) {
                if (this.fallbackNBTCheck.testString(null, text, context))
                    return true;
            } /*else if (stackComponent instanceof LoreComponent lore) {
                //todo avoid nbt based check if possible
            }*/

            try {
                NbtElement fallbackComponentNBT = ((ComponentType<Object>) this.componentType).getCodec()
                        .encodeStart(context.world.getRegistryManager().getOps(NbtOps.INSTANCE), stackComponent).getOrThrow();
                return this.fallbackNBTCheck.testPath(fallbackComponentNBT, 0, context);
            } catch (RuntimeException exception) {
                if (REPORTED_INCOMPATIBLE.add(sourceDescriptor)) {
                    PereiraCIT.logWarnLoading("Cannot compare component " + this.componentMetadata + " from "
                            + sourceDescriptor + ": " + exception.getMessage());
                }
                return false;
            }
        }
        return false;
    }
}
