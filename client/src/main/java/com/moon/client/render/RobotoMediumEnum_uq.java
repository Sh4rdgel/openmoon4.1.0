package com.moon.client.render;

import lombok.Generated;

public enum RobotoMediumEnum_uq {
    ROBOTO_MEDIUM(MsdfEnum_uo.MSDF, "Roboto-Medium", 0.2F, 0.04F, -0.99F),
    INTER_MEDIUM(MsdfEnum_uo.MSDF, "Inter-Medium", 0.35F, 0.05F, -0.97F),
    INTER_SEMI_BOLD(MsdfEnum_uo.MSDF, "Inter-SemiBold", 0.325F, 0.05F, -0.99F),
    TAHOMA(MsdfEnum_uo.MSDF, "Tahoma", 0.25F, 0.05F, -0.99F),
    VERDANA(MsdfEnum_uo.MSDF, "Verdana", 0.25F, 0.05F, -0.99F),
    SF(MsdfEnum_uo.MSDF, "SanFrancisco", 0.5F, 0.05F, -0.99F),
    SF_UI(MsdfEnum_uo.MSDF, "SFUI", 0.25F, 0.05F, -0.98F),
    MATERIAL_ICONS(MsdfEnum_uo.MSDF, "MaterialIcons-Regular", 0.25F, 0.03F, -0.99F),
    PRODUCT_SANS(MsdfEnum_uo.MSDF, "ProductSans", 0.1F, 0.04F, -0.97F),
    VOLTE_SEMI_BOLD(MsdfEnum_uo.MSDF, "Volte-SemiBold", 0.15F, 0.04F, -0.99F),
    MATERIAL_SYMBOLS_OUTLINED_REGULAR(MsdfEnum_uo.MSDF, "MaterialSymbolsOutlined-Regular", 0.3F, 0.03F, -0.99F);

    private final MsdfEnum_uo renderingType;
    private final String path;
    private final float smoothness;
    private final float boldModifier;
    private final float baseWeight;

    @Generated
    public MsdfEnum_uo renderingType() {
        return this.renderingType;
    }

    @Generated
    public String path() {
        return this.path;
    }

    @Generated
    public float smoothness() {
        return this.smoothness;
    }

    @Generated
    public float boldModifier() {
        return this.boldModifier;
    }

    @Generated
    public float baseWeight() {
        return this.baseWeight;
    }

    @Generated
    RobotoMediumEnum_uq(MsdfEnum_uo renderingType, String path, float smoothness, float boldModifier, float baseWeight) {
        this.renderingType = renderingType;
        this.path = path;
        this.smoothness = smoothness;
        this.boldModifier = boldModifier;
        this.baseWeight = baseWeight;
    }
}
