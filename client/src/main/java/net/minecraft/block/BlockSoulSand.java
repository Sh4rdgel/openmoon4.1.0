package net.minecraft.block;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.gtEvent2;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockSoulSand extends Block {
    public BlockSoulSand() {
        super(Material.sand, MapColor.brownColor);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World worldIn, BlockPos pos, IBlockState state) {
        float f = 0.125F;
        return new AxisAlignedBB(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 1 - f, pos.getZ() + 1);
    }

    @Override
    public void onEntityCollidedWithBlock(World worldIn, BlockPos pos, IBlockState state, Entity entityIn) {
        gtEvent2 slowdownEvent = new gtEvent2(gtEvent2.SneakingType.BLOCKS);
        MoonClass_ah.aJ().aj().publish(slowdownEvent);
        if (!slowdownEvent.cP()) {
            entityIn.motionX *= 0.4;
            entityIn.motionZ *= 0.4;
        }
    }
}
