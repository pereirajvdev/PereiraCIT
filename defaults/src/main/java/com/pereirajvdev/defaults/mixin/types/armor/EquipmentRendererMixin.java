package com.pereirajvdev.defaults.mixin.types.armor;

import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import com.pereirajvdev.defaults.mixin.types.armor.EquipmentRendererLayerTextureKeyAccessor;

import java.util.function.Function;

/** Resolves armor texture ids per render instead of using EquipmentRenderer's layer-only memoized value. */
@Mixin(EquipmentRenderer.class)
public abstract class EquipmentRendererMixin {
    @Redirect(
        method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/util/Identifier;)V",
        at = @At(value = "INVOKE", target = "Ljava/util/function/Function;apply(Ljava/lang/Object;)Ljava/lang/Object;", ordinal = 0)
    )
    @SuppressWarnings("rawtypes")
    private Object PereiraCIT$resolveArmorTexturePerRender(Function layerTextures, Object key) {
        EquipmentRendererLayerTextureKeyAccessor textureKey = (EquipmentRendererLayerTextureKeyAccessor) key;
        Identifier current = textureKey.PereiraCIT$getLayer().getFullTextureId(textureKey.PereiraCIT$getLayerType());
        return current;
    }
}
