package com.moon.client.render;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class MoonClass_rh {
    @Getter
    private final ParenthesesEnum_ri type;

    public abstract void a(MoonClass_ra state, char ch);

    protected boolean a(MoonClass_ra state) {
        return state.definingArray && !state.parsingString && !state.currentDefinition.isBlank() && !state.structArrayDefinition;
    }
}
