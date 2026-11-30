package com.moon.client.script;

import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.scripting.api.types.templates.GradientTemplate;

public class MoonClass_yc_yd extends MoonClass_yc<GradientTemplate> {
    public MoonClass_sj b(GradientTemplate template) {
        return MoonClass_sjImpl_sn.a(template.x, template.y, template.width, template.height, template.from, template.to, template.vertical);
    }
}
