package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class ModelBoat extends ModelBase {
    public ModelRenderer[] boatSides = new ModelRenderer[5];

    public ModelBoat() {
        this.boatSides[0] = new ModelRenderer(this, 0, 8);
        this.boatSides[1] = new ModelRenderer(this, 0, 0);
        this.boatSides[2] = new ModelRenderer(this, 0, 0);
        this.boatSides[3] = new ModelRenderer(this, 0, 0);
        this.boatSides[4] = new ModelRenderer(this, 0, 0);
        byte boatWidth = 24;
        byte sideHeight = 6;
        byte boatLength = 20;
        byte pivotY = 4;
        this.boatSides[0].addBox(-boatWidth / 2, -boatLength / 2 + 2, -3.0F, boatWidth, boatLength - 4, 4, 0.0F);
        this.boatSides[0].setRotationPoint(0.0F, pivotY, 0.0F);
        this.boatSides[1].addBox(-boatWidth / 2 + 2, -sideHeight - 1, -1.0F, boatWidth - 4, sideHeight, 2, 0.0F);
        this.boatSides[1].setRotationPoint(-boatWidth / 2 + 1, pivotY, 0.0F);
        this.boatSides[2].addBox(-boatWidth / 2 + 2, -sideHeight - 1, -1.0F, boatWidth - 4, sideHeight, 2, 0.0F);
        this.boatSides[2].setRotationPoint(boatWidth / 2 - 1, pivotY, 0.0F);
        this.boatSides[3].addBox(-boatWidth / 2 + 2, -sideHeight - 1, -1.0F, boatWidth - 4, sideHeight, 2, 0.0F);
        this.boatSides[3].setRotationPoint(0.0F, pivotY, -boatLength / 2 + 1);
        this.boatSides[4].addBox(-boatWidth / 2 + 2, -sideHeight - 1, -1.0F, boatWidth - 4, sideHeight, 2, 0.0F);
        this.boatSides[4].setRotationPoint(0.0F, pivotY, boatLength / 2 - 1);
        this.boatSides[0].rotateAngleX = (float) (Math.PI / 2);
        this.boatSides[1].rotateAngleY = (float) (Math.PI * 3.0 / 2.0);
        this.boatSides[2].rotateAngleY = (float) (Math.PI / 2);
        this.boatSides[3].rotateAngleY = (float) Math.PI;
    }

    @Override
    public void render(Entity entityIn, float p_78088_2_, float p_78088_3_, float p_78088_4_, float p_78088_5_, float p_78088_6_, float scale) {
        for (int i = 0; i < 5; i++) {
            this.boatSides[i].render(scale);
        }
    }
}
