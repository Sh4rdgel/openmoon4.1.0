package com.moon.client.script;

import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.scripting.api.types.templates.OutlinedRoundedRectTemplate;

public class MoonClass_yc_ye extends MoonClass_yc<OutlinedRoundedRectTemplate> {
    public MoonClass_sj b(OutlinedRoundedRectTemplate template) {
        return MoonClass_sjImpl_so.a(template.x, template.y, template.width, template.height, template.radius, template.thickness, template.color);
    }
}
