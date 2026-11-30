package net.minecraft.client.model;

import net.minecraft.client.renderer.WorldRenderer;

public class ModelBox {
    private final PositionTextureVertex[] vertexPositions;
    private final TexturedQuad[] quadList;
    public final float posX1;
    public final float posY1;
    public final float posZ1;
    public final float posX2;
    public final float posY2;
    public final float posZ2;
    public String boxName;

    public ModelBox(ModelRenderer renderer, int p_i46359_2_, int p_i46359_3_, float p_i46359_4_, float p_i46359_5_, float p_i46359_6_, int p_i46359_7_, int p_i46359_8_, int p_i46359_9_, float p_i46359_10_) {
        this(renderer, p_i46359_2_, p_i46359_3_, p_i46359_4_, p_i46359_5_, p_i46359_6_, p_i46359_7_, p_i46359_8_, p_i46359_9_, p_i46359_10_, renderer.mirror);
    }

    public ModelBox(ModelRenderer renderer, int[][] texOffsets, float x1, float y1, float z1, float dx, float dy, float dz, float delta, boolean mirror) {
        this.posX1 = x1;
        this.posY1 = y1;
        this.posZ1 = z1;
        this.posX2 = x1 + dx;
        this.posY2 = y1 + dy;
        this.posZ2 = z1 + dz;
        this.vertexPositions = new PositionTextureVertex[8];
        this.quadList = new TexturedQuad[6];
        float x2 = x1 + dx;
        float y2 = y1 + dy;
        float z2 = z1 + dz;
        x1 -= delta;
        y1 -= delta;
        z1 -= delta;
        x2 += delta;
        y2 += delta;
        z2 += delta;
        if (mirror) {
            float tempX = x2;
            x2 = x1;
            x1 = tempX;
        }

        PositionTextureVertex vertex0 = new PositionTextureVertex(x1, y1, z1, 0.0F, 0.0F);
        PositionTextureVertex vertex1 = new PositionTextureVertex(x2, y1, z1, 0.0F, 8.0F);
        PositionTextureVertex vertex2 = new PositionTextureVertex(x2, y2, z1, 8.0F, 8.0F);
        PositionTextureVertex vertex3 = new PositionTextureVertex(x1, y2, z1, 8.0F, 0.0F);
        PositionTextureVertex vertex4 = new PositionTextureVertex(x1, y1, z2, 0.0F, 0.0F);
        PositionTextureVertex vertex5 = new PositionTextureVertex(x2, y1, z2, 0.0F, 8.0F);
        PositionTextureVertex vertex6 = new PositionTextureVertex(x2, y2, z2, 8.0F, 8.0F);
        PositionTextureVertex vertex7 = new PositionTextureVertex(x1, y2, z2, 8.0F, 0.0F);
        this.vertexPositions[0] = vertex0;
        this.vertexPositions[1] = vertex1;
        this.vertexPositions[2] = vertex2;
        this.vertexPositions[3] = vertex3;
        this.vertexPositions[4] = vertex4;
        this.vertexPositions[5] = vertex5;
        this.vertexPositions[6] = vertex6;
        this.vertexPositions[7] = vertex7;
        this.quadList[0] = this.makeTexturedQuad(new PositionTextureVertex[]{vertex5, vertex1, vertex2, vertex6}, texOffsets[4], false, renderer.textureWidth, renderer.textureHeight);
        this.quadList[1] = this.makeTexturedQuad(new PositionTextureVertex[]{vertex0, vertex4, vertex7, vertex3}, texOffsets[5], false, renderer.textureWidth, renderer.textureHeight);
        this.quadList[2] = this.makeTexturedQuad(new PositionTextureVertex[]{vertex5, vertex4, vertex0, vertex1}, texOffsets[1], true, renderer.textureWidth, renderer.textureHeight);
        this.quadList[3] = this.makeTexturedQuad(new PositionTextureVertex[]{vertex2, vertex3, vertex7, vertex6}, texOffsets[0], true, renderer.textureWidth, renderer.textureHeight);
        this.quadList[4] = this.makeTexturedQuad(new PositionTextureVertex[]{vertex1, vertex0, vertex3, vertex2}, texOffsets[2], false, renderer.textureWidth, renderer.textureHeight);
        this.quadList[5] = this.makeTexturedQuad(new PositionTextureVertex[]{vertex4, vertex5, vertex6, vertex7}, texOffsets[3], false, renderer.textureWidth, renderer.textureHeight);
        if (mirror) {
            for (TexturedQuad quad : this.quadList) {
                quad.flipFace();
            }
        }
    }

    private TexturedQuad makeTexturedQuad(PositionTextureVertex[] vertices, int[] uv, boolean mirror, float texWidth, float texHeight) {
        return uv == null
            ? null
            : (
                mirror
                    ? new TexturedQuad(vertices, uv[2], uv[3], uv[0], uv[1], texWidth, texHeight)
                    : new TexturedQuad(vertices, uv[0], uv[1], uv[2], uv[3], texWidth, texHeight)
            );
    }

    public ModelBox(ModelRenderer renderer, int textureX, int textureY, float p_i46301_4_, float p_i46301_5_, float p_i46301_6_, int p_i46301_7_, int p_i46301_8_, int p_i46301_9_, float p_i46301_10_, boolean p_i46301_11_) {
        this.posX1 = p_i46301_4_;
        this.posY1 = p_i46301_5_;
        this.posZ1 = p_i46301_6_;
        this.posX2 = p_i46301_4_ + p_i46301_7_;
        this.posY2 = p_i46301_5_ + p_i46301_8_;
        this.posZ2 = p_i46301_6_ + p_i46301_9_;
        this.vertexPositions = new PositionTextureVertex[8];
        this.quadList = new TexturedQuad[6];
        float f = p_i46301_4_ + p_i46301_7_;
        float f1 = p_i46301_5_ + p_i46301_8_;
        float f2 = p_i46301_6_ + p_i46301_9_;
        p_i46301_4_ -= p_i46301_10_;
        p_i46301_5_ -= p_i46301_10_;
        p_i46301_6_ -= p_i46301_10_;
        f += p_i46301_10_;
        f1 += p_i46301_10_;
        f2 += p_i46301_10_;
        if (p_i46301_11_) {
            float f3 = f;
            f = p_i46301_4_;
            p_i46301_4_ = f3;
        }

        PositionTextureVertex positiontexturevertex7 = new PositionTextureVertex(p_i46301_4_, p_i46301_5_, p_i46301_6_, 0.0F, 0.0F);
        PositionTextureVertex positiontexturevertex = new PositionTextureVertex(f, p_i46301_5_, p_i46301_6_, 0.0F, 8.0F);
        PositionTextureVertex positiontexturevertex1 = new PositionTextureVertex(f, f1, p_i46301_6_, 8.0F, 8.0F);
        PositionTextureVertex positiontexturevertex2 = new PositionTextureVertex(p_i46301_4_, f1, p_i46301_6_, 8.0F, 0.0F);
        PositionTextureVertex positiontexturevertex3 = new PositionTextureVertex(p_i46301_4_, p_i46301_5_, f2, 0.0F, 0.0F);
        PositionTextureVertex positiontexturevertex4 = new PositionTextureVertex(f, p_i46301_5_, f2, 0.0F, 8.0F);
        PositionTextureVertex positiontexturevertex5 = new PositionTextureVertex(f, f1, f2, 8.0F, 8.0F);
        PositionTextureVertex positiontexturevertex6 = new PositionTextureVertex(p_i46301_4_, f1, f2, 8.0F, 0.0F);
        this.vertexPositions[0] = positiontexturevertex7;
        this.vertexPositions[1] = positiontexturevertex;
        this.vertexPositions[2] = positiontexturevertex1;
        this.vertexPositions[3] = positiontexturevertex2;
        this.vertexPositions[4] = positiontexturevertex3;
        this.vertexPositions[5] = positiontexturevertex4;
        this.vertexPositions[6] = positiontexturevertex5;
        this.vertexPositions[7] = positiontexturevertex6;
        this.quadList[0] = new TexturedQuad(
            new PositionTextureVertex[]{positiontexturevertex4, positiontexturevertex, positiontexturevertex1, positiontexturevertex5},
            textureX + p_i46301_9_ + p_i46301_7_,
            textureY + p_i46301_9_,
            textureX + p_i46301_9_ + p_i46301_7_ + p_i46301_9_,
            textureY + p_i46301_9_ + p_i46301_8_,
            renderer.textureWidth,
            renderer.textureHeight
        );
        this.quadList[1] = new TexturedQuad(
            new PositionTextureVertex[]{positiontexturevertex7, positiontexturevertex3, positiontexturevertex6, positiontexturevertex2}, textureX, textureY + p_i46301_9_, textureX + p_i46301_9_, textureY + p_i46301_9_ + p_i46301_8_, renderer.textureWidth, renderer.textureHeight
        );
        this.quadList[2] = new TexturedQuad(
            new PositionTextureVertex[]{positiontexturevertex4, positiontexturevertex3, positiontexturevertex7, positiontexturevertex}, textureX + p_i46301_9_, textureY, textureX + p_i46301_9_ + p_i46301_7_, textureY + p_i46301_9_, renderer.textureWidth, renderer.textureHeight
        );
        this.quadList[3] = new TexturedQuad(
            new PositionTextureVertex[]{positiontexturevertex1, positiontexturevertex2, positiontexturevertex6, positiontexturevertex5},
            textureX + p_i46301_9_ + p_i46301_7_,
            textureY + p_i46301_9_,
            textureX + p_i46301_9_ + p_i46301_7_ + p_i46301_7_,
            textureY,
            renderer.textureWidth,
            renderer.textureHeight
        );
        this.quadList[4] = new TexturedQuad(
            new PositionTextureVertex[]{positiontexturevertex, positiontexturevertex7, positiontexturevertex2, positiontexturevertex1},
            textureX + p_i46301_9_,
            textureY + p_i46301_9_,
            textureX + p_i46301_9_ + p_i46301_7_,
            textureY + p_i46301_9_ + p_i46301_8_,
            renderer.textureWidth,
            renderer.textureHeight
        );
        this.quadList[5] = new TexturedQuad(
            new PositionTextureVertex[]{positiontexturevertex3, positiontexturevertex4, positiontexturevertex5, positiontexturevertex6},
            textureX + p_i46301_9_ + p_i46301_7_ + p_i46301_9_,
            textureY + p_i46301_9_,
            textureX + p_i46301_9_ + p_i46301_7_ + p_i46301_9_ + p_i46301_7_,
            textureY + p_i46301_9_ + p_i46301_8_,
            renderer.textureWidth,
            renderer.textureHeight
        );
        if (p_i46301_11_) {
            for (TexturedQuad quad : this.quadList) {
                quad.flipFace();
            }
        }
    }

    public void render(WorldRenderer renderer, float scale) {
        for (TexturedQuad quad : this.quadList) {
            if (quad != null) {
                quad.draw(renderer, scale);
            }
        }
    }

    public ModelBox setBoxName(String name) {
        this.boxName = name;
        return this;
    }
}
