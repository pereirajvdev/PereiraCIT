package com.pereirajvdev.defaults;

import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtString;
import net.minecraft.util.Identifier;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import com.pereirajvdev.cit.CITContext;
import com.pereirajvdev.defaults.cit.conditions.ConditionNBT;
import com.pereirajvdev.defaults.cit.conditions.ConditionEnchantments;
import com.pereirajvdev.defaults.cit.types.TypeArmor;
import com.pereirajvdev.pack.format.PropertyGroup;
import com.pereirajvdev.pack.format.PropertySeparator;
import com.pereirajvdev.pack.format.PropertyValue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CitCompatibilityTest {
    @AfterEach
    void clearArmorTextureContext() {
        TypeArmor.clearActiveTextures();
    }

    @Test
    void legacyNamePatternMatchesAndRejectsDifferentName() throws Exception {
        PropertyGroup properties = PropertyGroup.tryParseGroup("test", Identifier.of("test", "cit/test.properties"),
                new ByteArrayInputStream(new byte[0]));
        ConditionNBT condition = new ConditionNBT();
        PropertyValue match = new PropertyValue("display.Name", "ipattern:ody*", PropertySeparator.EQUALS, 1,
                properties.identifier, properties.packName);
        condition.load(new com.pereirajvdev.pack.format.PropertyKey("citresewn", "nbt"), match, properties);

        NbtCompound display = new NbtCompound();
        display.put("Name", NbtString.of("ODY Pereira"));
        NbtCompound root = new NbtCompound();
        root.put("display", display);

        assertTrue(condition.testPath(root, 0, null));
        ConditionNBT mismatch = new ConditionNBT();
        mismatch.load(new com.pereirajvdev.pack.format.PropertyKey("citresewn", "nbt"),
                new PropertyValue("display.Name", "ipattern:other*", PropertySeparator.EQUALS, 2,
                        properties.identifier, properties.packName), properties);
        assertFalse(mismatch.testPath(root, 0, null));
    }

    @Test
    void legacyEnchantPathUsesPositionalNbtSemantics() throws Exception {
        PropertyGroup properties = PropertyGroup.tryParseGroup("test", Identifier.of("test", "cit/test.properties"),
                new ByteArrayInputStream(new byte[0]));
        ConditionNBT condition = new ConditionNBT();
        condition.load(new com.pereirajvdev.pack.format.PropertyKey("citresewn", "nbt"),
                new PropertyValue("Enchantments.1.id", "minecraft:protection", PropertySeparator.EQUALS, 1,
                        properties.identifier, properties.packName), properties);

        NbtCompound first = new NbtCompound();
        first.putString("id", "minecraft:unbreaking");
        NbtCompound second = new NbtCompound();
        second.putString("id", "minecraft:protection");
        net.minecraft.nbt.NbtList enchantments = new net.minecraft.nbt.NbtList();
        enchantments.add(first);
        enchantments.add(second);
        NbtCompound root = new NbtCompound();
        root.put("Enchantments", enchantments);

        assertTrue(condition.testPath(root, 0, null));
        second.putString("id", "minecraft:unbreaking");
        assertFalse(condition.testPath(root, 0, null));
    }

    @Test
    void legacyNumericEnchantmentIdMapsToModernIdentifier() throws Exception {
        PropertyGroup properties = PropertyGroup.tryParseGroup("test", Identifier.of("test", "cit/test.properties"),
                new ByteArrayInputStream(new byte[0]));
        ConditionEnchantments condition = new ConditionEnchantments();
        condition.load(new com.pereirajvdev.pack.format.PropertyKey("citresewn", "enchantmentIDs"),
                new PropertyValue(null, "19", PropertySeparator.EQUALS, 1, properties.identifier, properties.packName),
                properties);

        assertArrayEquals(new Identifier[]{Identifier.of("minecraft", "knockback")}, condition.getEnchantments());
    }

    @Test
    void armorMatchesExactVanillaLayerTextureNamesFromOdyPack() {
        Identifier diamond = Identifier.of("test", "textures/armor/ody_layer_1.png");
        TypeArmor.pushActiveTextures(Map.of("diamond_layer_1", diamond));
        assertEquals(diamond, TypeArmor.resolveActiveTexture(EquipmentModel.LayerType.HUMANOID,
                Identifier.of("minecraft", "diamond_layer_1")));

        Identifier leggings = Identifier.of("test", "textures/armor/ody_layer_2.png");
        TypeArmor.pushActiveTextures(Map.of("netherite_layer_2", leggings));
        assertEquals(leggings, TypeArmor.resolveActiveTexture(EquipmentModel.LayerType.HUMANOID_LEGGINGS,
                Identifier.of("minecraft", "netherite_layer_2")));
    }
}
