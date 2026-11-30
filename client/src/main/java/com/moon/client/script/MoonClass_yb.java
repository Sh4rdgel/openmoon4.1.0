package com.moon.client.script;

import com.moon.client.render.MoonClass_sj;
import com.moon.scripting.api.types.templates.GradientTemplate;
import com.moon.scripting.api.types.templates.OutlinedRoundedRectTemplate;
import com.moon.scripting.api.types.templates.RectTemplate;
import com.moon.scripting.api.types.templates.RenderTemplate;
import com.moon.scripting.api.types.templates.RoundedRectTemplate;
import com.moon.scripting.api.types.templates.TriangleTemplate;
import java.util.HashMap;
import java.util.Map;

public class MoonClass_yb {
    private static final Map<Class<?>, MoonClass_yc<?>> OJ = new HashMap<>();

    public static MoonClass_sj b(RenderTemplate template) {
        if (template == null) {
            return null;
        }

        MoonClass_yc converter = OJ.get(template.getClass());
        return converter == null ? null : converter.b(c(template));
    }

    private static <T> T c(Object value) {
        try {
            return (T)value;
        } catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        OJ.put(GradientTemplate.class, new MoonClass_yc_yd());
        OJ.put(RectTemplate.class, new MoonClass_yc_yf());
        OJ.put(RoundedRectTemplate.class, new MoonClass_yc_yg());
        OJ.put(OutlinedRoundedRectTemplate.class, new MoonClass_yc_ye());
        OJ.put(TriangleTemplate.class, new MoonClass_yc_yh());
    }
}
