package com.pereirajvdev.defaults.mixin.types.item;

import net.minecraft.client.render.model.UnbakedModel;
import net.minecraft.client.render.model.json.JsonUnbakedModel;
import net.minecraft.client.render.model.json.ModelElement;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;

@Mixin(JsonUnbakedModel.class)
public interface JsonUnbakedModelAccessor {
    @Accessor("elements")
    List<ModelElement> PereiraCIT$getElements();

    @Accessor("guiLight")
    UnbakedModel.GuiLight PereiraCIT$getGuiLight();

    @Accessor("ambientOcclusion")
    Boolean PereiraCIT$getAmbientOcclusion();

    @Accessor("transformations")
    ModelTransformation PereiraCIT$getTransformations();

    @Accessor("parentId")
    Identifier PereiraCIT$getParentId();

    @Accessor("parentId")
    void PereiraCIT$setParentId(Identifier parentId);

    @Accessor("parent")
    void PereiraCIT$setParent(net.minecraft.client.render.model.UnbakedModel parent);
}
