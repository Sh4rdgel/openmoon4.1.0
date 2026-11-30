package com.moon.client.render;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@AllArgsConstructor(access = AccessLevel.PACKAGE)
@Accessors(fluent = true)
@Getter
public enum RobotoMediumEnum_uq {
    ROBOTO_MEDIUM(MsdfEnum_uo.MSDF, "Roboto-Medium", "Roboto-Bold", null, 0.0125F, 0.0F, false),
    INTER_MEDIUM(MsdfEnum_uo.MSDF, "Inter-Medium", "Inter-Bold", null, 0.02F, 0.0F, false),
    INTER_SEMI_BOLD(MsdfEnum_uo.MSDF, "Inter-SemiBold", "Inter-ExtraBold", null, 0.0125F, 0.0F, false),
    TAHOMA(MsdfEnum_uo.MSDF, "Tahoma", null, null, 0.0125F, 0.03125F, false),
    VERDANA(MsdfEnum_uo.MSDF, "Verdana", null, null, 0.0125F, 0.03125F, false),
    SF(MsdfEnum_uo.MSDF, "SanFrancisco", null, "wght=700", 0.0125F, 0.0F, false),
    SF_UI(MsdfEnum_uo.MSDF, "SFUI", null, null, 0.016F, 0.025F, false),
    MATERIAL_ICONS(MsdfEnum_uo.MSDF, "MaterialIcons-Regular", null, null, 0.008F, 0.01875F, true),
    PRODUCT_SANS(MsdfEnum_uo.MSDF, "ProductSans", null, null, 0.02F, 0.025F, false),
    VOLTE_SEMI_BOLD(MsdfEnum_uo.MSDF, "Volte-SemiBold", null, null, 0.0125F, 0.025F, false),
    MATERIAL_SYMBOLS_OUTLINED_REGULAR(MsdfEnum_uo.MSDF, "MaterialSymbolsOutlined-Regular", null, "wght=700", 0.008F, 0.0F, true);

    private final MsdfEnum_uo renderingType;
    private final String path;
    private final String boldPath;
    private final String boldVariations;
    private final float smoothness;
    private final float boldModifier;
    private final boolean symbol;
}
