package com.moon.client.render;

public class MoonClass_rh_rl extends MoonClass_rh {
    public MoonClass_rh_rl() {
        super(ParenthesesEnum_ri.CLOSING_BRACES);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        if (state.definingArray && state.arrayAssign != null) {
            state.arrayAssign.flow().add(state.structAssign);
        } else if (state.typeDefinition != null) {
            state.typeDefinition.flow().add(state.structAssign);
        }

        if (state.definingStructType) {
            String fieldValue = state.parsingString ? state.currentDefinition : state.currentDefinition.replace(" ", "");
            state.structAssign.flow().add(new NameRecord_rg(state.assignName, fieldValue));
            state.definingStructType = false;
            state.currentDefinition = "";
            state.assignName = "";
        }

        state.definingStruct = false;
    }
}
