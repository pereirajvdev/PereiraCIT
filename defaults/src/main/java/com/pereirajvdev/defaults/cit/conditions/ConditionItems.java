package com.pereirajvdev.defaults.cit.conditions;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import com.pereirajvdev.api.CITConditionContainer;
import com.pereirajvdev.cit.CITContext;
import com.pereirajvdev.cit.builtin.conditions.IdentifierCondition;
import com.pereirajvdev.cit.builtin.conditions.ListCondition;
import com.pereirajvdev.cit.CITParsingException;
import com.pereirajvdev.pack.format.PropertyGroup;
import com.pereirajvdev.pack.format.PropertyKey;
import com.pereirajvdev.pack.format.PropertyValue;

import java.util.LinkedHashSet;
import java.util.Set;

public class ConditionItems extends ListCondition<ConditionItems.ItemCondition> {
    public static final CITConditionContainer<ConditionItems> CONTAINER = new CITConditionContainer<>(ConditionItems.class, ConditionItems::new,
            "items", "matchItems");

    public Item[] items = new Item[0];

    public ConditionItems() {
        super(ItemCondition.class, ItemCondition::new);
    }

    public ConditionItems(Item... items) {
        this();
        this.items = items;
    }

    @Override
    public void load(PropertyKey key, PropertyValue value, PropertyGroup properties) throws CITParsingException {
        super.load(key, value, properties);

        Set<Item> items = new LinkedHashSet<>();

        for (ItemCondition itemCondition : this.conditions)
            items.add(itemCondition.item);

        this.items = items.toArray(new Item[0]);
    }

    @Override
    public boolean test(CITContext context) {
        for (Item item : this.items)
            if (context.stack.getItem() == item)
                return true;

        return false;
    }

    protected static class ItemCondition extends IdentifierCondition {
        public Item item = null;

        @Override
        public void load(PropertyKey key, PropertyValue value, PropertyGroup properties) throws CITParsingException {
            super.load(key, value, properties);

            if (Registries.ITEM.containsId(this.value))
                this.item = Registries.ITEM.get(this.value);
            else {
                this.item = null;
                warn(this.value + " is not in the item registry", value, properties);
            }
        }

        @Override
        protected Identifier getValue(CITContext context) {
            return this.value;
        }
    }
}
