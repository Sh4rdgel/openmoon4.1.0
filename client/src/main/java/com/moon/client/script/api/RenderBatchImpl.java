package com.moon.client.script.api;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.script.MoonClass_xz;
import com.moon.client.script.MoonClass_yb;
import com.moon.client.via.MoonClass_qg;
import com.moon.scripting.api.types.render.RenderBatch;
import com.moon.scripting.api.types.templates.RenderTemplate;
import com.moon.scripting.api.types.templates.TextTemplate;
import java.util.ArrayList;
import java.util.List;

public class RenderBatchImpl extends RenderBatch {
    private final RectangleEnum_sk OF;
    private final List<RenderTemplate> OG = new ArrayList<>();

    public RenderBatchImpl(RectangleEnum_sk templateType) {
        this.OF = templateType;
    }

    @Override
    public void add(RenderTemplate template) {
        this.OG.add(template);
    }

    @Override
    public void render() {
        if (!this.OG.isEmpty()) {
            RenderTemplate firstTemplate = this.OG.get(0);
            MoonClass_qg renderer = this.a(firstTemplate);
            MoonClass_un font = null;

            for (RenderTemplate template : this.OG) {
                if (template instanceof TextTemplate textTemplate) {
                    if (font == null) {
                        RobotoMediumEnum_uq fontEnum = MoonClass_xz.a(textTemplate.font_type);
                        font = MoonClass_ah.aJ().aP().a(fontEnum);
                    }

                    if (textTemplate.shadow) {
                        font.b(renderer, textTemplate.text, textTemplate.size, textTemplate.x, textTemplate.y, textTemplate.color);
                    } else {
                        font.c(renderer, textTemplate.text, textTemplate.size, textTemplate.x, textTemplate.y, textTemplate.color);
                    }
                } else {
                    MoonClass_sj shape = MoonClass_yb.b(template);
                    if (shape != null) {
                        renderer.a(shape);
                    }
                }
            }

            renderer.render();
        }
    }

    private MoonClass_qg a(RenderTemplate template) {
        if (template instanceof TextTemplate textTemplate) {
            RobotoMediumEnum_uq fontEnum = MoonClass_xz.a(textTemplate.font_type);
            MoonClass_un font = MoonClass_ah.aJ().aP().a(fontEnum);
            return MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        } else {
            return MoonClass_qg.tf().b(this.OF).tm();
        }
    }
}
