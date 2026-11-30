package net.minecraft.init;

import com.mojang.authlib.GameProfile;
import java.io.PrintStream;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.LoggingPrintStream;
import net.minecraft.util.StringUtils;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Bootstrap {
    private static final PrintStream SYSOUT = System.out;
    private static boolean alreadyRegistered = false;
    private static final Logger LOGGER = LogManager.getLogger();

    public static boolean isRegistered() {
        return alreadyRegistered;
    }

    static void registerDispenserBehaviors() {
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.arrow, new BehaviorProjectileDispense() {
            @Override
            public IProjectile getProjectileEntity(World worldIn, IPosition position) {
                EntityArrow entityArrow = new EntityArrow(worldIn, position.getX(), position.getY(), position.getZ());
                entityArrow.canBePickedUp = 1;
                return entityArrow;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.egg, new BehaviorProjectileDispense() {
            @Override
            public IProjectile getProjectileEntity(World worldIn, IPosition position) {
                return new EntityEgg(worldIn, position.getX(), position.getY(), position.getZ());
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.snowball, new BehaviorProjectileDispense() {
            @Override
            public IProjectile getProjectileEntity(World worldIn, IPosition position) {
                return new EntitySnowball(worldIn, position.getX(), position.getY(), position.getZ());
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.experience_bottle, new BehaviorProjectileDispense() {
            @Override
            public IProjectile getProjectileEntity(World worldIn, IPosition position) {
                return new EntityExpBottle(worldIn, position.getX(), position.getY(), position.getZ());
            }

            @Override
            public float func_82498_a() {
                return super.func_82498_a() * 0.5F;
            }

            @Override
            public float func_82500_b() {
                return super.func_82500_b() * 1.25F;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.potionitem, new IBehaviorDispenseItem() {
            private final BehaviorDefaultDispenseItem field_150843_b = new BehaviorDefaultDispenseItem();

            @Override
            public ItemStack dispense(IBlockSource source, final ItemStack stack) {
                return ItemPotion.isSplash(stack.getMetadata()) ? (new BehaviorProjectileDispense() {
                    @Override
                    public IProjectile getProjectileEntity(World worldIn, IPosition position) {
                        return new EntityPotion(worldIn, position.getX(), position.getY(), position.getZ(), stack.copy());
                    }

                    @Override
                    public float func_82498_a() {
                        return super.func_82498_a() * 0.5F;
                    }

                    @Override
                    public float func_82500_b() {
                        return super.func_82500_b() * 1.25F;
                    }
                }).dispense(source, stack) : this.field_150843_b.dispense(source, stack);
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.spawn_egg, new BehaviorDefaultDispenseItem() {
            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                EnumFacing facing = BlockDispenser.getFacing(source.getBlockMetadata());
                double x = source.getX() + facing.getFrontOffsetX();
                double y = source.getBlockPos().getY() + 0.2F;
                double z = source.getZ() + facing.getFrontOffsetZ();
                Entity entity = ItemMonsterPlacer.spawnCreature(source.getWorld(), stack.getMetadata(), x, y, z);
                if (entity instanceof EntityLivingBase && stack.hasDisplayName()) {
                    entity.setCustomNameTag(stack.getDisplayName());
                }

                stack.splitStack(1);
                return stack;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.fireworks, new BehaviorDefaultDispenseItem() {
            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                EnumFacing facing = BlockDispenser.getFacing(source.getBlockMetadata());
                double x = source.getX() + facing.getFrontOffsetX();
                double y = source.getBlockPos().getY() + 0.2F;
                double z = source.getZ() + facing.getFrontOffsetZ();
                EntityFireworkRocket entity = new EntityFireworkRocket(source.getWorld(), x, y, z, stack);
                source.getWorld().spawnEntityInWorld(entity);
                stack.splitStack(1);
                return stack;
            }

            @Override
            public void playDispenseSound(IBlockSource source) {
                source.getWorld().playAuxSFX(1002, source.getBlockPos(), 0);
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.fire_charge, new BehaviorDefaultDispenseItem() {
            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                EnumFacing facing = BlockDispenser.getFacing(source.getBlockMetadata());
                IPosition x = BlockDispenser.getDispensePosition(source);
                double x2 = x.getX() + facing.getFrontOffsetX() * 0.3F;
                double y = x.getY() + facing.getFrontOffsetY() * 0.3F;
                double z = x.getZ() + facing.getFrontOffsetZ() * 0.3F;
                World world = source.getWorld();
                Random random = world.rand;
                double accelX = random.nextGaussian() * 0.05 + facing.getFrontOffsetX();
                double accelY = random.nextGaussian() * 0.05 + facing.getFrontOffsetY();
                double accelZ = random.nextGaussian() * 0.05 + facing.getFrontOffsetZ();
                world.spawnEntityInWorld(new EntitySmallFireball(world, x2, y, z, accelX, accelY, accelZ));
                stack.splitStack(1);
                return stack;
            }

            @Override
            public void playDispenseSound(IBlockSource source) {
                source.getWorld().playAuxSFX(1009, source.getBlockPos(), 0);
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.boat, new BehaviorDefaultDispenseItem() {
            private final BehaviorDefaultDispenseItem field_150842_b = new BehaviorDefaultDispenseItem();

            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                EnumFacing facing = BlockDispenser.getFacing(source.getBlockMetadata());
                World x = source.getWorld();
                double x2 = source.getX() + facing.getFrontOffsetX() * 1.125F;
                double y = source.getY() + facing.getFrontOffsetY() * 1.125F;
                double z = source.getZ() + facing.getFrontOffsetZ() * 1.125F;
                BlockPos world = source.getBlockPos().offset(facing);
                Material random = x.getBlockState(world).getBlock().getMaterial();
                double accelX;
                if (Material.water.equals(random)) {
                    accelX = 1.0;
                } else {
                    if (!Material.air.equals(random) || !Material.water.equals(x.getBlockState(world.down()).getBlock().getMaterial())) {
                        return this.field_150842_b.dispense(source, stack);
                    }

                    accelX = 0.0;
                }

                EntityBoat accelY = new EntityBoat(x, x2, y + accelX, z);
                x.spawnEntityInWorld(accelY);
                stack.splitStack(1);
                return stack;
            }

            @Override
            public void playDispenseSound(IBlockSource source) {
                source.getWorld().playAuxSFX(1000, source.getBlockPos(), 0);
            }
        });
        BehaviorDefaultDispenseItem bucketBehavior = new BehaviorDefaultDispenseItem() {
            private final BehaviorDefaultDispenseItem field_150841_b = new BehaviorDefaultDispenseItem();

            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                ItemBucket facing = (ItemBucket)stack.getItem();
                BlockPos x = source.getBlockPos().offset(BlockDispenser.getFacing(source.getBlockMetadata()));
                if (facing.tryPlaceContainedLiquid(source.getWorld(), x)) {
                    stack.setItem(Items.bucket);
                    stack.stackSize = 1;
                    return stack;
                } else {
                    return this.field_150841_b.dispense(source, stack);
                }
            }
        };
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.lava_bucket, bucketBehavior);
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.water_bucket, bucketBehavior);
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.bucket, new BehaviorDefaultDispenseItem() {
            private final BehaviorDefaultDispenseItem field_150840_b = new BehaviorDefaultDispenseItem();

            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                World facing = source.getWorld();
                BlockPos x = source.getBlockPos().offset(BlockDispenser.getFacing(source.getBlockMetadata()));
                IBlockState x2 = facing.getBlockState(x);
                Block y = x2.getBlock();
                Material y2 = y.getMaterial();
                Item z;
                if (Material.water.equals(y2) && y instanceof BlockLiquid && x2.getValue(BlockLiquid.LEVEL) == 0) {
                    z = Items.water_bucket;
                } else {
                    if (!Material.lava.equals(y2) || !(y instanceof BlockLiquid) || x2.getValue(BlockLiquid.LEVEL) != 0) {
                        return super.dispenseStack(source, stack);
                    }

                    z = Items.lava_bucket;
                }

                facing.setBlockToAir(x);
                if (--stack.stackSize == 0) {
                    stack.setItem(z);
                    stack.stackSize = 1;
                } else if (source.<TileEntityDispenser>getBlockTileEntity().addItemStack(new ItemStack(z)) < 0) {
                    this.field_150840_b.dispense(source, new ItemStack(z));
                }

                return stack;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.flint_and_steel, new BehaviorDefaultDispenseItem() {
            private boolean field_150839_b = true;

            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                World facing = source.getWorld();
                BlockPos x = source.getBlockPos().offset(BlockDispenser.getFacing(source.getBlockMetadata()));
                if (facing.isAirBlock(x)) {
                    facing.setBlockState(x, Blocks.fire.getDefaultState());
                    if (stack.attemptDamageItem(1, facing.rand)) {
                        stack.stackSize = 0;
                    }
                } else if (facing.getBlockState(x).getBlock() == Blocks.tnt) {
                    Blocks.tnt.onBlockDestroyedByPlayer(facing, x, Blocks.tnt.getDefaultState().withProperty(BlockTNT.EXPLODE, Boolean.TRUE));
                    facing.setBlockToAir(x);
                } else {
                    this.field_150839_b = false;
                }

                return stack;
            }

            @Override
            public void playDispenseSound(IBlockSource source) {
                if (this.field_150839_b) {
                    source.getWorld().playAuxSFX(1000, source.getBlockPos(), 0);
                } else {
                    source.getWorld().playAuxSFX(1001, source.getBlockPos(), 0);
                }
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.dye, new BehaviorDefaultDispenseItem() {
            private boolean field_150838_b = true;

            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                if (EnumDyeColor.WHITE == EnumDyeColor.byDyeDamage(stack.getMetadata())) {
                    World facing = source.getWorld();
                    BlockPos x = source.getBlockPos().offset(BlockDispenser.getFacing(source.getBlockMetadata()));
                    if (ItemDye.applyBonemeal(stack, facing, x)) {
                        if (!facing.isRemote) {
                            facing.playAuxSFX(2005, x, 0);
                        }
                    } else {
                        this.field_150838_b = false;
                    }

                    return stack;
                } else {
                    return super.dispenseStack(source, stack);
                }
            }

            @Override
            public void playDispenseSound(IBlockSource source) {
                if (this.field_150838_b) {
                    source.getWorld().playAuxSFX(1000, source.getBlockPos(), 0);
                } else {
                    source.getWorld().playAuxSFX(1001, source.getBlockPos(), 0);
                }
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Item.getItemFromBlock(Blocks.tnt), new BehaviorDefaultDispenseItem() {
            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                World facing = source.getWorld();
                BlockPos x = source.getBlockPos().offset(BlockDispenser.getFacing(source.getBlockMetadata()));
                EntityTNTPrimed x2 = new EntityTNTPrimed(facing, x.getX() + 0.5, x.getY(), x.getZ() + 0.5, null);
                facing.spawnEntityInWorld(x2);
                facing.playSoundAtEntity(x2, "game.tnt.primed", 1.0F, 1.0F);
                stack.stackSize--;
                return stack;
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.skull, new BehaviorDefaultDispenseItem() {
            private boolean field_179240_b = true;

            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                World facing = source.getWorld();
                EnumFacing x = BlockDispenser.getFacing(source.getBlockMetadata());
                BlockPos x2 = source.getBlockPos().offset(x);
                BlockSkull y = Blocks.skull;
                if (!facing.isAirBlock(x2) || !y.canDispenserPlace(facing, x2, stack)) {
                    this.field_179240_b = false;
                } else if (!facing.isRemote) {
                    facing.setBlockState(x2, y.getDefaultState().withProperty(BlockSkull.FACING, EnumFacing.UP), 3);
                    TileEntity y2 = facing.getTileEntity(x2);
                    if (y2 instanceof TileEntitySkull) {
                        if (stack.getMetadata() == 3) {
                            GameProfile z = null;
                            if (stack.isOnItemFrame()) {
                                NBTTagCompound z2 = stack.getTagCompound();
                                if (z2.hasKey("SkullOwner", 10)) {
                                    z = NBTUtil.readGameProfileFromNBT(z2.getCompoundTag("SkullOwner"));
                                } else if (z2.hasKey("SkullOwner", 8)) {
                                    String entity = z2.getString("SkullOwner");
                                    if (!StringUtils.isNullOrEmpty(entity)) {
                                        z = new GameProfile(null, entity);
                                    }
                                }
                            }

                            ((TileEntitySkull)y2).setPlayerProfile(z);
                        } else {
                            ((TileEntitySkull)y2).setSkullRotation(stack.getMetadata());
                        }

                        ((TileEntitySkull)y2).setType(x.getOpposite().getHorizontalIndex() * 4);
                        Blocks.skull.checkWitherSpawn(facing, x2, (TileEntitySkull)y2);
                    }

                    stack.stackSize--;
                }

                return stack;
            }

            @Override
            public void playDispenseSound(IBlockSource source) {
                if (this.field_179240_b) {
                    source.getWorld().playAuxSFX(1000, source.getBlockPos(), 0);
                } else {
                    source.getWorld().playAuxSFX(1001, source.getBlockPos(), 0);
                }
            }
        });
        BlockDispenser.dispenseBehaviorRegistry.putObject(Item.getItemFromBlock(Blocks.pumpkin), new BehaviorDefaultDispenseItem() {
            private boolean field_179241_b = true;

            @Override
            public ItemStack dispenseStack(IBlockSource source, ItemStack stack) {
                World facing = source.getWorld();
                BlockPos x = source.getBlockPos().offset(BlockDispenser.getFacing(source.getBlockMetadata()));
                BlockPumpkin x2 = (BlockPumpkin)Blocks.pumpkin;
                if (facing.isAirBlock(x) && x2.canDispenserPlace(facing, x)) {
                    if (!facing.isRemote) {
                        facing.setBlockState(x, x2.getDefaultState(), 3);
                    }

                    stack.stackSize--;
                } else {
                    this.field_179241_b = false;
                }

                return stack;
            }

            @Override
            public void playDispenseSound(IBlockSource source) {
                if (this.field_179241_b) {
                    source.getWorld().playAuxSFX(1000, source.getBlockPos(), 0);
                } else {
                    source.getWorld().playAuxSFX(1001, source.getBlockPos(), 0);
                }
            }
        });
    }

    public static void register() {
        if (!alreadyRegistered) {
            alreadyRegistered = true;
            if (LOGGER.isDebugEnabled()) {
                redirectOutputToLog();
            }

            Block.registerBlocks();
            BlockFire.init();
            Item.registerItems();
            StatList.init();
            registerDispenserBehaviors();
        }
    }

    private static void redirectOutputToLog() {
        System.setErr(new LoggingPrintStream("STDERR", System.err));
        System.setOut(new LoggingPrintStream("STDOUT", SYSOUT));
    }

    public static void printToSYSOUT(String p_179870_0_) {
        SYSOUT.println(p_179870_0_);
    }
}
