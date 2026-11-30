package com.moon.client.ui;

import com.moon.client.setting.InventoryLayoutSetting;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yo;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yq;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_yk_yy;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_yk_za;

public final class MoonClass_aat {
    public static MoonClass_aaj_aas a(MoonClass_aak parent, MoonClass_yk setting, float x, float y, float width) {
        MoonClass_aaj_aas component = switch (setting.OM()) {
            case BOOLEAN -> new MoonClass_aan(parent, (MoonClass_yk_yp)setting, x, y, width, 18.5F);
            case INTEGER -> new MoonClass_aaj_aas_aba(parent, (MoonClass_yk_yv)setting, x, y, width, 22.0F);
            case FLOAT -> new MoonClass_aaj_aas_aaz(parent, (MoonClass_yk_yt)setting, x, y, width, 22.0F);
            case MODE -> new MoonClass_aaj_aas_aax(parent, (MoonClass_yk_yx<?>)setting, x, y, width, 38.0F);
            case ENUM -> new MoonClass_aaj_aas_aaw(parent, (MoonClass_yk_ys<?>)setting, x, y, width, 38.0F);
            case GROUP -> new MoonClass_aaj_aas_aav(parent, (MoonClass_yk_yu)setting, x, y, width, 23.5F);
            case MULTIPLE_CHOICE -> new MoonClass_aaj_aas_aay(parent, (MoonClass_yk_yz<?>)setting, x, y, width, 25.0F);
            case COLOR -> new MoonClass_aap(parent, (MoonClass_yk_yr)setting, x, y, width, 22.0F);
            case STRING -> new MoonClass_aaj_aas_aau(parent, (MoonClass_yk_za)setting, x, y, width, 31.5F);
            case BUTTON -> new MoonClass_aao(parent, (MoonClass_yk_yq)setting, x, y, width, 22.0F);
            case BEZIER -> new MoonClass_aam(parent, (MoonClass_yk_yo)setting, x, y, width, 22.0F);
            case MODULAR_LIST -> new MoonClass_aar(parent, (MoonClass_yk_yy)setting, x, y, width, 38.0F);
            case INVENTORY_LAYOUT -> new MoonClass_aaq(parent, (InventoryLayoutSetting)setting, x, y, width);
            default -> null;
        };
        if (component == null) {
            return null;
        }

        if (setting.OQ() != null) {
            component.TX(new MoonClass_abx_aca(component));
        }

        component.init();
        return component;
    }
}
