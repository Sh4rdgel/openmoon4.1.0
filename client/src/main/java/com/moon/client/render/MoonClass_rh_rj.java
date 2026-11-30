package com.moon.client.render;

import java.util.ArrayList;

public class MoonClass_rh_rj extends MoonClass_rh {
    public MoonClass_rh_rj() {
        super(ParenthesesEnum_ri.BRACES);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        if (state.definingArray) {
            state.structArrayDefinition = true;
        }

        state.structAssign = new NameRecord_rf(state.currentDefinition.trim(), new ArrayList<>());
        state.definingStruct = true;
    }
}
