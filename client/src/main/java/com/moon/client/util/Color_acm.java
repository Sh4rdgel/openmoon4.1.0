package com.moon.client.util;

import java.awt.Color;
import java.awt.color.ColorSpace;

public class Color_acm extends Color {
    public Color_acm(int red, int green, int blue) {
        super(red, green, blue);
    }

    public Color_acm(int red, int green, int blue, int alpha) {
        super(red, green, blue, alpha);
    }

    public Color_acm(int rgba) {
        super(rgba, true);
    }

    public Color_acm(int rgb, boolean hasAlpha) {
        super(rgb, hasAlpha);
    }

    public Color_acm(float red, float green, float blue) {
        super(red, green, blue);
    }

    public Color_acm(float red, float green, float blue, float alpha) {
        super(red, green, blue, alpha);
    }

    public Color_acm(ColorSpace cspace, float[] components, float alpha) {
        super(cspace, components, alpha);
    }

    public static Color_acm u(double hueDegrees) {
        float hue = (float)(1.0 - hueDegrees / 360.0);
        int rgb = Color.HSBtoRGB(hue, 1.0F, 1.0F);
        return new Color_acm(new Color(rgb).getRGB());
    }

    public Color_acm brighter() {
        return new Color_acm(super.brighter().getRGB());
    }

    public Color_acm darker() {
        return new Color_acm(super.darker().getRGB());
    }

    public Color_acm aU(int alpha) {
        alpha = (int)this.b(alpha, 0.0, 255.0);
        return new Color_acm(this.getRed(), this.getGreen(), this.getBlue(), alpha);
    }

    public Color_acm cs(float alpha) {
        int clampedAlpha = (int)this.b(alpha * 255.0F, 0.0, 255.0);
        return new Color_acm(this.getRed(), this.getGreen(), this.getBlue(), clampedAlpha);
    }

    public Color_acm ct(float saturation) {
        float[] hsb = new float[3];
        Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), hsb);
        return new Color_acm(new Color(Color.HSBtoRGB(hsb[0], saturation, hsb[2])).getRGB());
    }

    public Color_acm cu(float brightness) {
        float[] hsb = new float[3];
        Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), hsb);
        return new Color_acm(new Color(Color.HSBtoRGB(hsb[0], hsb[1], brightness)).getRGB());
    }

    public int aV(int brightnessPercent) {
        float brightness = brightnessPercent / 100.0F;
        float[] hsb = new float[3];
        Color.RGBtoHSB(this.getRed(), this.getGreen(), this.getBlue(), hsb);
        return new Color(Color.HSBtoRGB(hsb[0], hsb[1], brightness)).getRGB();
    }

    private double b(double value, double min, double max) {
        return value > max ? max : Math.max(value, min);
    }
}
