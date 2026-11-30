package com.moon.client.render;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class MoonClass_qz<T> {
    private static final Map<ParenthesesEnum_ri, MoonClass_rh> TYPE_MAP = new HashMap<ParenthesesEnum_ri, MoonClass_rh>() {
        {
            this.put(ParenthesesEnum_ri.PARENTHESES, new MoonClass_rh_rq());
            this.put(ParenthesesEnum_ri.CLOSING_PARENTHESES, new MoonClass_rh_rn());
            this.put(ParenthesesEnum_ri.QUOTATION, new MoonClass_rh_rr());
            this.put(ParenthesesEnum_ri.BRACKET, new MoonClass_rh_rk());
            this.put(ParenthesesEnum_ri.CLOSING_BRACKET, new MoonClass_rh_rm());
            this.put(ParenthesesEnum_ri.BRACES, new MoonClass_rh_rj());
            this.put(ParenthesesEnum_ri.CLOSING_BRACES, new MoonClass_rh_rl());
            this.put(ParenthesesEnum_ri.EQUALS, new MoonClass_rh_rp());
            this.put(ParenthesesEnum_ri.COMMA, new MoonClass_rh_ro());
        }
    };
    private final ContentRecord_qq<T> file;
    private final MoonClass_ra state = new MoonClass_ra();

    public List<NameRecord_rc> ur() {
        String content = this.file.content();
        String[] lines = content.split("\n");

        for (String line : lines) {
            char[] chars = line.toCharArray();

            for (char ch : chars) {
                ParenthesesEnum_ri tokenType = ParenthesesEnum_ri.typeOf(ch);
                if (tokenType != null) {
                    MoonClass_rh handler = TYPE_MAP.get(tokenType);
                    handler.a(this.state, ch);
                } else {
                    this.state.currentDefinition = this.state.currentDefinition + ch;
                }
            }

            if (this.state.definingStructType) {
                String fieldValue = this.state.parsingString ? this.state.currentDefinition : this.state.currentDefinition.replace(" ", "");
                this.state.structAssign.flow().add(new NameRecord_rg(this.state.assignName, fieldValue));
                this.state.definingStructType = false;
                this.state.assignName = "";
            }

            if (this.a(this.state)) {
                List arrayFlow = this.state.arrayAssign.flow();
                arrayFlow.add(new ValueRecord_re(this.state.currentDefinition));
            }

            this.state.currentDefinition = "";
        }

        return this.state.definitions;
    }

    private boolean a(MoonClass_ra parserState) {
        return parserState.definingArray && !parserState.parsingString && !parserState.currentDefinition.isBlank() && !parserState.structArrayDefinition;
    }
}
