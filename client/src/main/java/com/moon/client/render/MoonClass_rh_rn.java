package com.moon.client.render;

public class MoonClass_rh_rn extends MoonClass_rh {
    public MoonClass_rh_rn() {
        super(ParenthesesEnum_ri.CLOSING_PARENTHESES);
    }

    @Override
    public void a(MoonClass_ra state, char ch) {
        NameRecord_rc definition = state.typeDefinition;
        if (definition != null && state.typeDefinition.flow().isEmpty()) {
            definition.flow().add(new ValueRecord_re(state.currentDefinition));
        }

        state.definitions.add(definition);
        state.typeDefinition = null;
        state.definingType = false;
    }
}
