package net.minecraft.client.renderer.block.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.IVertexProducer;
import net.optifine.model.QuadBounds;

public class BakedQuad implements IVertexProducer {
    protected int[] vertexData;
    protected final int tintIndex;
    protected EnumFacing face;
    protected TextureAtlasSprite sprite;
    private int[] vertexDataSingle = null;
    private QuadBounds quadBounds;
    private boolean quadEmissiveChecked;
    private BakedQuad quadEmissive;

    public BakedQuad(int[] vertexDataIn, int tintIndexIn, EnumFacing faceIn, TextureAtlasSprite spriteIn) {
        this.vertexData = vertexDataIn;
        this.tintIndex = tintIndexIn;
        this.face = faceIn;
        this.sprite = spriteIn;
        this.fixVertexData();
    }

    public BakedQuad(int[] vertexDataIn, int tintIndexIn, EnumFacing faceIn) {
        this.vertexData = vertexDataIn;
        this.tintIndex = tintIndexIn;
        this.face = faceIn;
        this.fixVertexData();
    }

    public TextureAtlasSprite getSprite() {
        if (this.sprite == null) {
            this.sprite = getSpriteByUv(this.getVertexData());
        }

        return this.sprite;
    }

    public int[] getVertexData() {
        this.fixVertexData();
        return this.vertexData;
    }

    public boolean hasTintIndex() {
        return this.tintIndex != -1;
    }

    public int getTintIndex() {
        return this.tintIndex;
    }

    public EnumFacing getFace() {
        if (this.face == null) {
            this.face = FaceBakery.getFacingFromVertexData(this.getVertexData());
        }

        return this.face;
    }

    public int[] getVertexDataSingle() {
        if (this.vertexDataSingle == null) {
            this.vertexDataSingle = makeVertexDataSingle(this.getVertexData(), this.getSprite());
        }

        return this.vertexDataSingle;
    }

    private static int[] makeVertexDataSingle(int[] data, TextureAtlasSprite atlasSprite) {
        int[] singleData = (int[])data.clone();
        int stride = singleData.length / 4;

        for (int i = 0; i < 4; i++) {
            int offset = i * stride;
            float u = Float.intBitsToFloat(singleData[offset + 4]);
            float v = Float.intBitsToFloat(singleData[offset + 4 + 1]);
            float singleU = atlasSprite.toSingleU(u);
            float singleV = atlasSprite.toSingleV(v);
            singleData[offset + 4] = Float.floatToRawIntBits(singleU);
            singleData[offset + 4 + 1] = Float.floatToRawIntBits(singleV);
        }

        return singleData;
    }

    private static TextureAtlasSprite getSpriteByUv(int[] data) {
        float minU = 1.0F;
        float minV = 1.0F;
        float maxU = 0.0F;
        float maxV = 0.0F;
        int stride = data.length / 4;

        for (int i = 0; i < 4; i++) {
            int offset = i * stride;
            float u = Float.intBitsToFloat(data[offset + 4]);
            float v = Float.intBitsToFloat(data[offset + 4 + 1]);
            minU = Math.min(minU, u);
            minV = Math.min(minV, v);
            maxU = Math.max(maxU, u);
            maxV = Math.max(maxV, v);
        }

        float midU = (minU + maxU) / 2.0F;
        float midV = (minV + maxV) / 2.0F;
        return Minecraft.getMinecraft().getTextureMapBlocks().getIconByUV(midU, midV);
    }

    protected void fixVertexData() {
        if (Config.isShowGlErrors()) {
            if (this.vertexData.length == 28) {
                this.vertexData = expandVertexData(this.vertexData);
            }
        } else if (this.vertexData.length == 56) {
            this.vertexData = compactVertexData(this.vertexData);
        }
    }

    private static int[] expandVertexData(int[] data) {
        int stride = data.length / 4;
        int newStride = stride * 2;
        int[] expanded = new int[newStride * 4];

        for (int i = 0; i < 4; i++) {
            System.arraycopy(data, i * stride, expanded, i * newStride, stride);
        }

        return expanded;
    }

    private static int[] compactVertexData(int[] data) {
        int stride = data.length / 4;
        int newStride = stride / 2;
        int[] compacted = new int[newStride * 4];

        for (int i = 0; i < 4; i++) {
            System.arraycopy(data, i * stride, compacted, i * newStride, newStride);
        }

        return compacted;
    }

    public QuadBounds getQuadBounds() {
        if (this.quadBounds == null) {
            this.quadBounds = new QuadBounds(this.getVertexData());
        }

        return this.quadBounds;
    }

    public float getMidX() {
        QuadBounds bounds = this.getQuadBounds();
        return (bounds.getMaxX() + bounds.getMinX()) / 2.0F;
    }

    public double getMidY() {
        QuadBounds bounds = this.getQuadBounds();
        return (bounds.getMaxY() + bounds.getMinY()) / 2.0F;
    }

    public double getMidZ() {
        QuadBounds bounds = this.getQuadBounds();
        return (bounds.getMaxZ() + bounds.getMinZ()) / 2.0F;
    }

    public boolean isFaceQuad() {
        QuadBounds bounds = this.getQuadBounds();
        return bounds.isFullQuad(this.face);
    }

    public boolean isFullQuad() {
        QuadBounds bounds = this.getQuadBounds();
        return bounds.isFaceQuad(this.face);
    }

    public boolean isFullFaceQuad() {
        return this.isFullQuad() && this.isFaceQuad();
    }

    public BakedQuad getQuadEmissive() {
        if (!this.quadEmissiveChecked) {
            if (this.quadEmissive == null && this.sprite != null && this.sprite.spriteEmissive != null) {
                this.quadEmissive = new BreakingFour(this, this.sprite.spriteEmissive);
            }

            this.quadEmissiveChecked = true;
        }

        return this.quadEmissive;
    }

    @Override
    public String toString() {
        return "vertex: " + this.vertexData.length / 7 + ", tint: " + this.tintIndex + ", facing: " + this.face + ", sprite: " + this.sprite;
    }

    @Override
    public void pipe(IVertexConsumer consumer) {
    }
}
