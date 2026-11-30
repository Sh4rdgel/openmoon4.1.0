package com.moon.client.render;

import java.util.ArrayList;

public class MoonClass_rh_rk extends MoonClass_rh {
    public MoonClass_rh_rk() {
        super(ParenthesesEnum_ri.BRACKET);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        if (!state.definingType) {
            throw new RuntimeException_qy("Cannot assign array to nothing");
        }

        state.definingArray = true;
        state.arrayAssign = new FlowRecord_rd(new ArrayList<>());
    }
}
