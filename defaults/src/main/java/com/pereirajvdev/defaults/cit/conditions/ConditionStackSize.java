package com.pereirajvdev.defaults.cit.conditions;

import com.pereirajvdev.api.CITConditionContainer;
import com.pereirajvdev.cit.CITContext;
import com.pereirajvdev.cit.builtin.conditions.IntegerCondition;

public class ConditionStackSize extends IntegerCondition {
    public static final CITConditionContainer<ConditionStackSize> CONTAINER = new CITConditionContainer<>(ConditionStackSize.class, ConditionStackSize::new,
            "stack_size", "stackSize", "amount");

    public ConditionStackSize() {
        super(true, false, false);
    }

    @Override
    protected int getValue(CITContext context) {
        return context.stack.getCount();
    }
}
