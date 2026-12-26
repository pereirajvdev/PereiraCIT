package com.pereirajvdev.defaults.mixin.types.item;

import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedModelManager;
import net.minecraft.client.util.ModelIdentifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.pereirajvdev.defaults.cit.types.TypeItem;

@Mixin(BakedModelManager.class)
public class BakedModelManagerMixin implements TypeItem.BakedModelManagerMixinAccess {
    private BakedModel PereiraCIT$forcedMojankModel = null;

    @Inject(method = "getModel", cancellable = true, at =
    @At("HEAD"))
    private void PereiraCIT$getCITMojankModel(ModelIdentifier id, CallbackInfoReturnable<BakedModel> cir) {
        if (PereiraCIT$forcedMojankModel != null) {
            cir.setReturnValue(PereiraCIT$forcedMojankModel);
            PereiraCIT$forcedMojankModel = null;
        }
    }

    @Override
    public void PereiraCIT$forceMojankModel(BakedModel model) {
        this.PereiraCIT$forcedMojankModel = model;
    }
}
