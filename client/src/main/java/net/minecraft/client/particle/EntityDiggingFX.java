package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityDiggingFX extends EntityFX {
    private final IBlockState sourceState;
    private BlockPos sourcePos;
    private int brightnessCacheAge = -1;
    private int brightnessCache;

    protected EntityDiggingFX(World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double xSpeedIn, double ySpeedIn, double zSpeedIn, IBlockState state) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn);
        this.sourceState = state;
        this.setParticleIcon(Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getTexture(state));
        this.particleGravity = state.getBlock().blockParticleGravity;
        this.particleRed = this.particleGreen = this.particleBlue = 0.6F;
        this.particleScale /= 2.0F;
    }

    public EntityDiggingFX setBlockPos(BlockPos pos) {
        this.sourcePos = pos;
        if (this.sourceState.getBlock() == Blocks.grass) {
            return this;
        }

        int i = this.sourceState.getBlock().colorMultiplier(this.worldObj, pos);
        this.particleRed *= (i >> 16 & 0xFF) / 255.0F;
        this.particleGreen *= (i >> 8 & 0xFF) / 255.0F;
        this.particleBlue *= (i & 0xFF) / 255.0F;
        return this;
    }

    public EntityDiggingFX func_174845_l() {
        this.sourcePos = new BlockPos(this.posX, this.posY, this.posZ);
        Block block = this.sourceState.getBlock();
        if (block != Blocks.grass) {
            int i = block.getRenderColor(this.sourceState);
            this.particleRed *= (i >> 16 & 0xFF) / 255.0F;
            this.particleGreen *= (i >> 8 & 0xFF) / 255.0F;
            this.particleBlue *= (i & 0xFF) / 255.0F;
        }

        return this;
    }

    @Override
    public int getFXLayer() {
        return 1;
    }

    @Override
    public void renderParticle(WorldRenderer worldRendererIn, Entity entityIn, float partialTicks, float rotationX, float rotationZ, float rotationYZ, float rotationXY, float rotationXZ) {
        float f = (this.particleTextureIndexX + this.particleTextureJitterX / 4.0F) / 16.0F;
        float f1 = f + 0.015609375F;
        float f2 = (this.particleTextureIndexY + this.particleTextureJitterY / 4.0F) / 16.0F;
        float f3 = f2 + 0.015609375F;
        float f4 = 0.1F * this.particleScale;
        if (this.particleIcon != null) {
            f = this.particleIcon.getInterpolatedU(this.particleTextureJitterX / 4.0F * 16.0F);
            f1 = this.particleIcon.getInterpolatedU((this.particleTextureJitterX + 1.0F) / 4.0F * 16.0F);
            f2 = this.particleIcon.getInterpolatedV(this.particleTextureJitterY / 4.0F * 16.0F);
            f3 = this.particleIcon.getInterpolatedV((this.particleTextureJitterY + 1.0F) / 4.0F * 16.0F);
        }

        float f5 = (float)(this.prevPosX + (this.posX - this.prevPosX) * partialTicks - interpPosX);
        float f6 = (float)(this.prevPosY + (this.posY - this.prevPosY) * partialTicks - interpPosY);
        float f7 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * partialTicks - interpPosZ);
        int i = this.getBrightnessForRender(partialTicks);
        int j = i >> 16 & 65535;
        int k = i & 65535;
        worldRendererIn.a(
            f5 - rotationX * f4 - rotationXY * f4,
            f6 - rotationZ * f4,
            f7 - rotationYZ * f4 - rotationXZ * f4,
            f,
            f3,
            this.particleRed,
            this.particleGreen,
            this.particleBlue,
            1.0F,
            j,
            k
        );
        worldRendererIn.a(
            f5 - rotationX * f4 + rotationXY * f4,
            f6 + rotationZ * f4,
            f7 - rotationYZ * f4 + rotationXZ * f4,
            f,
            f2,
            this.particleRed,
            this.particleGreen,
            this.particleBlue,
            1.0F,
            j,
            k
        );
        worldRendererIn.a(
            f5 + rotationX * f4 + rotationXY * f4,
            f6 + rotationZ * f4,
            f7 + rotationYZ * f4 + rotationXZ * f4,
            f1,
            f2,
            this.particleRed,
            this.particleGreen,
            this.particleBlue,
            1.0F,
            j,
            k
        );
        worldRendererIn.a(
            f5 + rotationX * f4 - rotationXY * f4,
            f6 - rotationZ * f4,
            f7 + rotationYZ * f4 - rotationXZ * f4,
            f1,
            f3,
            this.particleRed,
            this.particleGreen,
            this.particleBlue,
            1.0F,
            j,
            k
        );
    }

    @Override
    public int getBrightnessForRender(float partialTicks) {
        if (this.brightnessCacheAge == this.particleAge) {
            return this.brightnessCache;
        }

        int i = super.getBrightnessForRender(partialTicks);
        if (i == 0 && this.worldObj.isBlockLoaded(this.sourcePos)) {
            i = this.worldObj.getCombinedLight(this.sourcePos, 0);
        }

        this.brightnessCacheAge = this.particleAge;
        this.brightnessCache = i;
        return i;
    }

    @Override
    public boolean Qx() {
        return true;
    }

    public static class Factory implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(int particleID, World worldIn, double xCoordIn, double yCoordIn, double zCoordIn, double xSpeedIn, double ySpeedIn, double zSpeedIn, int... p_178902_15_) {
            return new EntityDiggingFX(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, Block.getStateById(p_178902_15_[0])).func_174845_l();
        }
    }
}
