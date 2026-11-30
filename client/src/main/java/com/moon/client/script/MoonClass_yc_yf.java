package com.moon.client.script;

import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.scripting.api.types.templates.RectTemplate;

public class MoonClass_yc_yf extends MoonClass_yc<RectTemplate> {
    public MoonClass_sj b(RectTemplate template) {
        return MoonClass_sjImpl_sp.b(template.x, template.y, template.width, template.height, template.color);
    }
}
