package com.moon.client.render;

public class MoonClass_rh_rr extends MoonClass_rh {
    public MoonClass_rh_rr() {
        super(ParenthesesEnum_ri.QUOTATION);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        if (!state.parsingString) {
            state.currentDefinition = "";
            state.parsingString = true;
        } else {
            state.parsingString = false;
        }
    }
}
