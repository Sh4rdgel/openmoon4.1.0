package net.minecraft.tileentity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.util.vector.Vector4f;

public abstract class TileEntity {
    private static final Logger logger = LogManager.getLogger();
    private static final Map<String, Class<? extends TileEntity>> nameToClassMap = Maps.newHashMap();
    private static final Map<Class<? extends TileEntity>, String> classToNameMap = Maps.newHashMap();
    protected World worldObj;
    protected BlockPos pos = BlockPos.ORIGIN;
    protected boolean tileEntityInvalid;
    private int blockMetadata = -1;
    protected Block blockType;
    public boolean occluded;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private Vector4f projected;

    private static void addMapping(Class<? extends TileEntity> cl, String id) {
        if (nameToClassMap.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate id: " + id);
        }

        nameToClassMap.put(id, cl);
        classToNameMap.put(cl, id);
    }

    public World getWorld() {
        return this.worldObj;
    }

    public void setWorldObj(World worldIn) {
        this.worldObj = worldIn;
    }

    public boolean hasWorldObj() {
        return this.worldObj != null;
    }

    public void readFromNBT(NBTTagCompound compound) {
        this.pos = new BlockPos(compound.getInteger("x"), compound.getInteger("y"), compound.getInteger("z"));
    }

    public void writeToNBT(NBTTagCompound compound) {
        String s = classToNameMap.get(this.getClass());
        if (s == null) {
            throw new RuntimeException(this.getClass() + " is missing a mapping! This is a bug!");
        }

        compound.setString("id", s);
        compound.setInteger("x", this.pos.getX());
        compound.setInteger("y", this.pos.getY());
        compound.setInteger("z", this.pos.getZ());
    }

    public static TileEntity createAndLoadEntity(NBTTagCompound nbt) {
        TileEntity tileentity = null;

        try {
            Class oclass = nameToClassMap.get(nbt.getString("id"));
            if (oclass != null) {
                tileentity = (TileEntity)oclass.getDeclaredConstructor().newInstance();
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        if (tileentity != null) {
            tileentity.readFromNBT(nbt);
        } else {
            logger.warn("Skipping BlockEntity with id " + nbt.getString("id"));
        }

        return tileentity;
    }

    public int getBlockMetadata() {
        if (this.blockMetadata == -1) {
            IBlockState iblockstate = this.worldObj.getBlockState(this.pos);
            this.blockMetadata = iblockstate.getBlock().getMetaFromState(iblockstate);
        }

        return this.blockMetadata;
    }

    public void markDirty() {
        if (this.worldObj != null) {
            IBlockState iblockstate = this.worldObj.getBlockState(this.pos);
            this.blockMetadata = iblockstate.getBlock().getMetaFromState(iblockstate);
            this.worldObj.markChunkDirty(this.pos, this);
            if (this.getBlockType() != Blocks.air) {
                this.worldObj.updateComparatorOutputLevel(this.pos, this.getBlockType());
            }
        }
    }

    public double getDistanceSq(double x, double y, double z) {
        double d0 = this.pos.getX() + 0.5 - x;
        double d1 = this.pos.getY() + 0.5 - y;
        double d2 = this.pos.getZ() + 0.5 - z;
        return d0 * d0 + d1 * d1 + d2 * d2;
    }

    public double getMaxRenderDistanceSquared() {
        return 4096.0;
    }

    public BlockPos getPos() {
        return this.pos;
    }

    public Block getBlockType() {
        if (this.blockType == null) {
            this.blockType = this.worldObj.getBlockState(this.pos).getBlock();
        }

        return this.blockType;
    }

    public Packet getDescriptionPacket() {
        return null;
    }

    public boolean func_183000_F() {
        return this.tileEntityInvalid;
    }

    public void validate() {
        this.tileEntityInvalid = true;
    }

    public void updateContainingBlockInfo() {
        this.tileEntityInvalid = false;
    }

    public boolean receiveClientEvent(int id, int type) {
        return false;
    }

    public void invalidate() {
        this.blockType = null;
        this.blockMetadata = -1;
    }

    public AxisAlignedBB ayB() {
        AxisAlignedBB axisalignedbb = AxisAlignedBB.aIs;
        Block block = this.blockType;
        if (block == Blocks.enchanting_table) {
            axisalignedbb = new AxisAlignedBB(this.getPos(), this.getPos().add(1, 1, 1));
        } else if (block == Blocks.chest || block == Blocks.trapped_chest) {
            axisalignedbb = new AxisAlignedBB(this.getPos().add(-1, 0, -1), this.getPos().add(2, 2, 2));
        } else if (block != null && block != Blocks.beacon) {
            AxisAlignedBB collisionBox;
            try {
                collisionBox = block.getCollisionBoundingBox(this.worldObj, this.getPos(), this.worldObj.getBlockState(this.getPos()));
            } catch (Exception exception) {
                collisionBox = new AxisAlignedBB(this.getPos().add(-1, 0, -1), this.getPos().add(1, 1, 1));
            }

            if (collisionBox != null) {
                axisalignedbb = collisionBox;
            }
        }

        return axisalignedbb;
    }

    public void addInfoToCrashReport(CrashReportCategory reportCategory) {
        reportCategory.addCrashSectionCallable("Name", () -> classToNameMap.get(this.getClass()) + " // " + this.getClass().getCanonicalName());
        if (this.worldObj != null) {
            CrashReportCategory.addBlockInfo(reportCategory, this.pos, this.getBlockType(), this.getBlockMetadata());
            reportCategory.addCrashSectionCallable(
                "Actual block type",
                () -> {
                    int blockId = Block.getIdFromBlock(this.worldObj.getBlockState(this.pos).getBlock());

                    try {
                        return String.format(
                            "ID #%d (%s // %s)", blockId, Block.getBlockById(blockId).getUnlocalizedName(), Block.getBlockById(blockId).getClass().getCanonicalName()
                        );
                    } catch (Throwable throwable) {
                        return "ID #" + blockId;
                    }
                }
            );
            reportCategory.addCrashSectionCallable("Actual block data value", () -> {
                IBlockState blockId = this.worldObj.getBlockState(this.pos);
                int metadata = blockId.getBlock().getMetaFromState(blockId);
                if (metadata < 0) {
                    return "Unknown? (Got " + metadata + ")";
                }

                String throwable = String.format("%4s", Integer.toBinaryString(metadata)).replace(" ", "0");
                return String.format("%1$d / 0x%1$X / 0b%2$s", metadata, throwable);
            });
        }
    }

    public void setPos(BlockPos posIn) {
        this.pos = posIn;
    }

    public boolean isInvalid() {
        return false;
    }

    static {
        addMapping(TileEntityFurnace.class, "Furnace");
        addMapping(TileEntityChest.class, "Chest");
        addMapping(TileEntityEnderChest.class, "EnderChest");
        addMapping(BlockJukebox.TileEntityJukebox.class, "RecordPlayer");
        addMapping(TileEntityDispenser.class, "Trap");
        addMapping(TileEntityDropper.class, "Dropper");
        addMapping(TileEntitySign.class, "Sign");
        addMapping(TileEntityMobSpawner.class, "MobSpawner");
        addMapping(TileEntityNote.class, "Music");
        addMapping(TileEntityPiston.class, "Piston");
        addMapping(TileEntityBrewingStand.class, "Cauldron");
        addMapping(TileEntityEnchantmentTable.class, "EnchantTable");
        addMapping(TileEntityEndPortal.class, "Airportal");
        addMapping(TileEntityCommandBlock.class, "Control");
        addMapping(TileEntityBeacon.class, "Beacon");
        addMapping(TileEntitySkull.class, "Skull");
        addMapping(TileEntityDaylightDetector.class, "DLDetector");
        addMapping(TileEntityHopper.class, "Hopper");
        addMapping(TileEntityComparator.class, "Comparator");
        addMapping(TileEntityFlowerPot.class, "FlowerPot");
        addMapping(TileEntityBanner.class, "Banner");
    }
}
