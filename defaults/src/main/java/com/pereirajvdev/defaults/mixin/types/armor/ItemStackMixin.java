package com.pereirajvdev.defaults.mixin.types.armor;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import com.pereirajvdev.cit.CITCache;
import com.pereirajvdev.defaults.cit.types.TypeArmor;

@Mixin(ItemStack.class)
public class ItemStackMixin implements TypeArmor.CITCacheArmor {
    private final CITCache.Single<TypeArmor> PereiraCIT$cacheTypeArmor = new CITCache.Single<>(TypeArmor.CONTAINER::getRealTimeCIT);

    @Override
    public CITCache.Single<TypeArmor> PereiraCIT$getCacheTypeArmor() {
        return this.PereiraCIT$cacheTypeArmor;
    }
}
