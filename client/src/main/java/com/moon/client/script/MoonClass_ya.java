package com.moon.client.script;

import com.moon.client.render.RectangleEnum_sk;
import com.moon.scripting.api.enums.TemplateType;

public class MoonClass_ya {
    public static RectangleEnum_sk a(TemplateType templateType) {
        switch (templateType) {
            case RECT:
                return RectangleEnum_sk.RECTANGLE;
            case TEXT:
                return RectangleEnum_sk.MSDF;
            case GRADIENT:
                return RectangleEnum_sk.GRADIENT;
            case TRIANGLE:
                return RectangleEnum_sk.TRIANGLE;
            case ROUNDED_RECT:
                return RectangleEnum_sk.ROUNDED_RECTANGLE;
            case OUTLINED_ROUNDED_RECT:
                return RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE;
            default:
                return RectangleEnum_sk.RECTANGLE;
        }
    }
}
