package com.moon.client.script;

import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.scripting.api.enums.CustomFontType;

public class MoonClass_xz {
    public static RobotoMediumEnum_uq a(CustomFontType fontType) {
        switch (fontType) {
            case SF:
                return RobotoMediumEnum_uq.SF;
            case TAHOMA:
                return RobotoMediumEnum_uq.TAHOMA;
            case VERDANA:
                return RobotoMediumEnum_uq.VERDANA;
            case INTER_MEDIUM:
                return RobotoMediumEnum_uq.INTER_MEDIUM;
            case PRODUCT_SANS:
                return RobotoMediumEnum_uq.PRODUCT_SANS;
            case ROBOTO_MEDIUM:
                return RobotoMediumEnum_uq.ROBOTO_MEDIUM;
            case MATERIAL_ICONS:
                return RobotoMediumEnum_uq.MATERIAL_ICONS;
            case VOLTE_SEMI_BOLD:
                return RobotoMediumEnum_uq.VOLTE_SEMI_BOLD;
            case MATERIAL_SYMBOLS_OUTLINED_REGULAR:
                return RobotoMediumEnum_uq.MATERIAL_SYMBOLS_OUTLINED_REGULAR;
            default:
                return RobotoMediumEnum_uq.VERDANA;
        }
    }
}
