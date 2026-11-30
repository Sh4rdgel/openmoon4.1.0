package com.moon.client.render;

import java.util.List;

public class MoonClass_rh_ro extends MoonClass_rh {
    public MoonClass_rh_ro() {
        super(ParenthesesEnum_ri.COMMA);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        if (state.definingStruct && state.definingStructType) {
            List structFlow = state.structAssign.flow();
            String fieldValue = state.parsingString ? state.currentDefinition : state.currentDefinition.replace(" ", "");
            structFlow.add(new NameRecord_rg(state.assignName, fieldValue));
            state.assignName = "";
            state.currentDefinition = "";
            state.definingStructType = false;
        } else if (this.a(state)) {
            List arrayFlow = state.arrayAssign.flow();
            arrayFlow.add(new ValueRecord_re(state.currentDefinition));
            state.currentDefinition = "";
        } else {
            state.currentDefinition = state.currentDefinition + ch;
        }
    }
}
