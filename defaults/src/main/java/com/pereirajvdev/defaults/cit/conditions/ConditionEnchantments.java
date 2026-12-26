package com.pereirajvdev.defaults.cit.conditions;

import net.minecraft.util.Identifier;
import com.pereirajvdev.api.CITConditionContainer;
import com.pereirajvdev.cit.CITCondition;
import com.pereirajvdev.cit.CITContext;
import com.pereirajvdev.cit.builtin.conditions.IdentifierCondition;
import com.pereirajvdev.cit.builtin.conditions.ListCondition;
import com.pereirajvdev.cit.CITParsingException;
import com.pereirajvdev.defaults.compat.LegacyNbtUtils;
import com.pereirajvdev.pack.format.PropertyGroup;
import com.pereirajvdev.pack.format.PropertyKey;
import com.pereirajvdev.pack.format.PropertyValue;

import java.util.Set;

public class ConditionEnchantments extends ListCondition<ConditionEnchantments.EnchantmentCondition> {
    public static final CITConditionContainer<ConditionEnchantments> CONTAINER = new CITConditionContainer<>(ConditionEnchantments.class, ConditionEnchantments::new,
            "enchantments", "enchantmentIDs");

    public ConditionEnchantments() {
        super(EnchantmentCondition.class, EnchantmentCondition::new);
    }

    public Identifier[] getEnchantments() {
        Identifier[] enchantments = new Identifier[this.conditions.length];

        for (int i = 0; i < this.conditions.length; i++)
            enchantments[i] = this.conditions[i].getValue(null);

        return enchantments;
    }

    @Override
    public Set<Class<? extends CITCondition>> siblingConditions() {
        return Set.of(ConditionEnchantmentLevels.class);
    }

    protected static class EnchantmentCondition extends IdentifierCondition {
        @Override
        public void load(PropertyKey key, PropertyValue value, PropertyGroup properties) throws CITParsingException {
            try {
                int legacyId = Integer.parseInt(value.value());
                Identifier mapped = LegacyNbtUtils.LEGACY_ENCHANTMENT_IDS.get(legacyId);
                if (mapped != null) {
                    this.value = mapped;
                    return;
                }
                throw new CITParsingException("Unknown legacy enchantment ID " + legacyId, properties, value.position());
            } catch (NumberFormatException ignored) {
                super.load(key, value, properties);
            }
        }

        @Override
        public boolean test(CITContext context) {
            return context.enchantments().containsKey(this.value);
        }

        @Override
        protected Identifier getValue(CITContext context) {
            return this.value;
        }
    }
}
