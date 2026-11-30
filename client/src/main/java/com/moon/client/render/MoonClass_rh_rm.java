package com.moon.client.render;

import java.util.List;

public class MoonClass_rh_rm extends MoonClass_rh {
    public MoonClass_rh_rm() {
        super(ParenthesesEnum_ri.CLOSING_BRACKET);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        if (state.definingType && state.typeDefinition != null) {
            if (this.a(state)) {
                List arrayFlow = state.arrayAssign.flow();
                arrayFlow.add(new ValueRecord_re(state.currentDefinition));
            }

            state.typeDefinition.flow().add(state.arrayAssign);
            state.definingArray = false;
            state.arrayAssign = null;
        } else {
            throw new RuntimeException_qy("Cannot assign array to nothing");
        }
    }
}
