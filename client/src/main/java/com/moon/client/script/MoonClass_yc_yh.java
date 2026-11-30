package com.moon.client.script;

import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_sjImpl_sx;
import com.moon.scripting.api.types.templates.TriangleTemplate;

public class MoonClass_yc_yh extends MoonClass_yc<TriangleTemplate> {
    public MoonClass_sj b(TriangleTemplate template) {
        return MoonClass_sjImpl_sx.b(template.top_x, template.top_y, template.left_x, template.left_x, template.right_x, template.right_y, template.color);
    }
}
