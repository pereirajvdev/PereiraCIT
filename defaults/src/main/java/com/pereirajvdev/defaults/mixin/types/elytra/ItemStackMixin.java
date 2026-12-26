package com.pereirajvdev.defaults.mixin.types.elytra;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import com.pereirajvdev.cit.CITCache;
import com.pereirajvdev.defaults.cit.types.TypeElytra;

@Mixin(ItemStack.class)
public class ItemStackMixin implements TypeElytra.CITCacheElytra {
    private final CITCache.Single<TypeElytra> PereiraCIT$cacheTypeElytra = new CITCache.Single<>(TypeElytra.CONTAINER::getRealTimeCIT);

    @Override
    public CITCache.Single<TypeElytra> PereiraCIT$getCacheTypeElytra() {
        return this.PereiraCIT$cacheTypeElytra;
    }
}
