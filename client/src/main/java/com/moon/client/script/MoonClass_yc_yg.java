package com.moon.client.script;

import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.scripting.api.types.templates.RoundedRectTemplate;

public class MoonClass_yc_yg extends MoonClass_yc<RoundedRectTemplate> {
    public MoonClass_sj b(RoundedRectTemplate template) {
        return MoonClass_sjImpl_sq.a(template.x, template.y, template.width, template.height, template.radius, template.color);
    }
}
