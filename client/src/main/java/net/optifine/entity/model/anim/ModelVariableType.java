package net.optifine.entity.model.anim;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.src.Config;

public enum ModelVariableType {
    POS_X("tx"),
    POS_Y("ty"),
    POS_Z("tz"),
    ANGLE_X("rx"),
    ANGLE_Y("ry"),
    ANGLE_Z("rz"),
    OFFSET_X("ox"),
    OFFSET_Y("oy"),
    OFFSET_Z("oz"),
    SCALE_X("sx"),
    SCALE_Y("sy"),
    SCALE_Z("sz");

    private final String name;
    public static ModelVariableType[] VALUES = values();

    ModelVariableType(String var3) {
        this.name = var3;
    }

    public String getName() {
        return this.name;
    }

    public float getFloat(ModelRenderer var1) {
        switch (this) {
            case POS_X:
                return var1.rotationPointX;
            case POS_Y:
                return var1.rotationPointY;
            case POS_Z:
                return var1.rotationPointZ;
            case ANGLE_X:
                return var1.rotateAngleX;
            case ANGLE_Y:
                return var1.rotateAngleY;
            case ANGLE_Z:
                return var1.rotateAngleZ;
            case OFFSET_X:
                return var1.offsetX;
            case OFFSET_Y:
                return var1.offsetY;
            case OFFSET_Z:
                return var1.offsetZ;
            case SCALE_X:
                return var1.scaleX;
            case SCALE_Y:
                return var1.scaleY;
            case SCALE_Z:
                return var1.scaleZ;
            default:
                Config.error("GetFloat not supported for: " + this);
                return 0.0F;
        }
    }

    public void setFloat(ModelRenderer key, float value) {
        switch (this) {
            case POS_X:
                key.rotationPointX = value;
                return;
            case POS_Y:
                key.rotationPointY = value;
                return;
            case POS_Z:
                key.rotationPointZ = value;
                return;
            case ANGLE_X:
                key.rotateAngleX = value;
                return;
            case ANGLE_Y:
                key.rotateAngleY = value;
                return;
            case ANGLE_Z:
                key.rotateAngleZ = value;
                return;
            case OFFSET_X:
                key.offsetX = value;
                return;
            case OFFSET_Y:
                key.offsetY = value;
                return;
            case OFFSET_Z:
                key.offsetZ = value;
                return;
            case SCALE_X:
                key.scaleX = value;
                return;
            case SCALE_Y:
                key.scaleY = value;
                return;
            case SCALE_Z:
                key.scaleZ = value;
                return;
            default:
                Config.error("SetFloat not supported for: " + this);
        }
    }

    public static ModelVariableType parse(String var0) {
        for (ModelVariableType var4 : VALUES) {
            if (var4.getName().equals(var0)) {
                return var4;
            }
        }

        return null;
    }
}
