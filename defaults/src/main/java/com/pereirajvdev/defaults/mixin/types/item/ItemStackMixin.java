package com.pereirajvdev.defaults.mixin.types.item;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import com.pereirajvdev.cit.CITCache;
import com.pereirajvdev.defaults.cit.types.TypeItem;

@Mixin(ItemStack.class)
public class ItemStackMixin implements TypeItem.CITCacheItem {
    private final CITCache.Single<TypeItem> PereiraCIT$cacheTypeItem = new CITCache.Single<>(TypeItem.CONTAINER::getRealTimeCIT);

    @Override
    public CITCache.Single<TypeItem> PereiraCIT$getCacheTypeItem() {
        return this.PereiraCIT$cacheTypeItem;
    }
}
