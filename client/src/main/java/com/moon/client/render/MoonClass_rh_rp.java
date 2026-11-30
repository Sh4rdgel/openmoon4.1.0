package com.moon.client.render;

public class MoonClass_rh_rp extends MoonClass_rh {
    public MoonClass_rh_rp() {
        super(ParenthesesEnum_ri.EQUALS);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        if (state.definingStruct && !state.definingStructType) {
            state.assignName = state.currentDefinition.trim();
            state.currentDefinition = "";
            state.definingStructType = true;
        } else {
            state.currentDefinition = state.currentDefinition + ch;
        }
    }
}
