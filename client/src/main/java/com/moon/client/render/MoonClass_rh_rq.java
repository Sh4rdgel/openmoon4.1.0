package com.moon.client.render;

import java.util.ArrayList;

public class MoonClass_rh_rq extends MoonClass_rh {
    public MoonClass_rh_rq() {
        super(ParenthesesEnum_ri.PARENTHESES);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        state.definingType = true;
        state.typeDefinition = new NameRecord_rc(state.currentDefinition, new ArrayList<>());
        state.currentDefinition = "";
    }
}
