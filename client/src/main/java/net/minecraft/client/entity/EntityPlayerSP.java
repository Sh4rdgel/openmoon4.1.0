package net.minecraft.client.entity;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPEvent;
import com.moon.client.event.impl.EntityPlayerSPOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.gtEvent2;
import com.moon.client.module.impl.movement.SprintModule;
import com.moon.client.via.MoonClass_adq;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiCommandBlock;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.Potion;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.World;

public class EntityPlayerSP extends AbstractClientPlayer {
    public final NetHandlerPlayClient sendQueue;
    private final StatFileWriter statWriter;
    public MovementInput movementInput;
    public int sprintingTicksLeft;
    public float renderArmYaw;
    public float renderArmPitch;
    public float prevRenderArmYaw;
    public float prevRenderArmPitch;
    public float timeInPortal;
    public float prevTimeInPortal;
    public float lastReportedYaw;
    public float lastReportedPitch;
    protected Minecraft mc;
    public int sprintToggleTimer;
    private double lastReportedPosX;
    private double lastReportedPosY;
    private double lastReportedPosZ;
    private boolean serverSneakState;
    private boolean serverSprintState;
    private int positionUpdateTicks;
    private boolean hasValidHealth;
    private String clientBrand;
    private int horseJumpPowerCounter;
    private float horseJumpPower;
    public float renderPitch;
    public float lastRenderPitch;
    public float renderYaw;
    public float lastRenderYaw;
    public boolean stopEntityOnAttack;
    private SprintModule moduleSprint;
    public double lastGroundY;

    public EntityPlayerSP(Minecraft mcIn, World worldIn, NetHandlerPlayClient netHandler, StatFileWriter statFile) {
        super(worldIn, netHandler.getGameProfile());
        this.sendQueue = netHandler;
        this.statWriter = statFile;
        this.mc = mcIn;
        this.dimension = 0;
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        return false;
    }

    @Override
    public void heal(float healAmount) {
    }

    @Override
    public void mountEntity(Entity entityIn) {
        super.mountEntity(entityIn);
        if (entityIn instanceof EntityMinecart) {
            this.mc.getSoundHandler().playSound(new MovingSoundMinecartRiding(this, (EntityMinecart)entityIn));
        }
    }

    @Override
    public void updateRiderPosition() {
        if (this.worldObj.isBlockLoaded(new BlockPos(this.posX, 0.0, this.posZ))) {
            MoonClass_ah.aJ()
                .aj()
                .publish(new EntityPlayerSPUpdateRiderPositionEvent(EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE, 0.0, 0.0, 0.0, 0.0F, 0.0F, false));
            super.updateRiderPosition();
            if (this.isRiding()) {
                this.sendQueue.l(new C03PacketPlayer.C05PacketPlayerLook(this.rotationYaw, this.rotationPitch, this.onGround));
                this.sendQueue.l(new C0CPacketInput(this.moveStrafing, this.moveForward, this.movementInput.jump, this.movementInput.sneak));
            } else {
                this.onUpdateWalkingPlayer();
            }
        }
    }

    public void onUpdateWalkingPlayer() {
        double d0 = this.posX - this.lastTickPosX;
        double d1 = this.posZ - this.lastTickPosZ;
        this.previousHorizontalSpeed = Math.sqrt(d0 * d0 + d1 * d1);
        EntityPlayerSPUpdateRiderPositionEvent event = new EntityPlayerSPUpdateRiderPositionEvent(
            EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE,
            this.posX,
            this.getCollisionBoundingBox().minY,
            this.posZ,
            this.rotationYaw,
            this.rotationPitch,
            this.onGround
        );
        MoonClass_ah.aJ().aj().publish(event);
        if (event.cP()) {
            MoonClass_ah.aJ()
                .aj()
                .publish(
                    new EntityPlayerSPUpdateRiderPositionEvent(
                        EntityPlayerSPUpdateRiderPositionEvent.PreType.POST,
                        this.posX,
                        this.getCollisionBoundingBox().minY,
                        this.posZ,
                        this.rotationYaw,
                        this.rotationPitch,
                        this.onGround
                    )
                );
        } else {
            if (this.onGround) {
                this.lastGroundY = this.posY;
            }

            boolean flag2 = this.getAlwaysRenderNameTagForRender();
            if (flag2 != this.serverSprintState) {
                if (flag2) {
                    this.sendQueue.l(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SPRINTING));
                } else {
                    this.sendQueue.l(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SPRINTING));
                }

                this.stopEntityOnAttack = false;
                this.serverSprintState = flag2;
            }

            boolean flag3 = this.canRenderOnFire();
            if (flag3 != this.serverSneakState) {
                if (flag3) {
                    this.sendQueue.l(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.START_SNEAKING));
                } else {
                    this.sendQueue.l(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.STOP_SNEAKING));
                }

                this.serverSneakState = flag3;
            }

            if (this.isCurrentViewEntity()) {
                double d2 = event.x() - this.lastReportedPosX;
                double d3 = event.y() - this.lastReportedPosY;
                double d4 = event.z() - this.lastReportedPosZ;
                double d5 = event.yaw() - this.lastReportedYaw;
                double d6 = event.pitch() - this.lastReportedPitch;
                boolean flag = d2 * d2 + d3 * d3 + d4 * d4 > 9.0E-4 || this.positionUpdateTicks >= 20;
                boolean flag1 = d5 != 0.0 || d6 != 0.0;
                if (this.ridingEntity == null) {
                    if (flag && flag1) {
                        this.sendQueue.l(new C03PacketPlayer.C06PacketPlayerPosLook(event.x(), event.y(), event.z(), event.yaw(), event.pitch(), event.dt()));
                    } else if (flag) {
                        this.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(event.x(), event.y(), event.z(), event.dt()));
                    } else if (flag1) {
                        this.sendQueue.l(new C03PacketPlayer.C05PacketPlayerLook(event.yaw(), event.pitch(), event.dt()));
                    } else if (MoonClass_adq.getAbp().getAbv() <= 47) {
                        this.sendQueue.l(new C03PacketPlayer(event.dt()));
                    }
                } else {
                    this.sendQueue.l(new C03PacketPlayer.C06PacketPlayerPosLook(this.motionX, -999.0, this.motionZ, event.yaw(), event.pitch(), event.dt()));
                    flag = false;
                }

                this.positionUpdateTicks++;
                if (flag) {
                    this.lastReportedPosX = event.x();
                    this.lastReportedPosY = event.y();
                    this.lastReportedPosZ = event.z();
                    this.positionUpdateTicks = 0;
                }

                if (flag1) {
                    this.lastReportedYaw = event.yaw();
                    this.lastReportedPitch = event.pitch();
                }

                this.lastRenderPitch = this.renderPitch;
                this.renderPitch = event.pitch();
                this.lastRenderYaw = this.renderYaw;
                this.renderYaw = event.yaw();
                this.rotationYawHead = event.yaw();
            }

            MoonClass_ah.aJ()
                .aj()
                .publish(
                    new EntityPlayerSPUpdateRiderPositionEvent(
                        EntityPlayerSPUpdateRiderPositionEvent.PreType.POST, event.x(), event.y(), event.z(), event.yaw(), event.pitch(), event.dt()
                    )
                );
        }
    }

    @Override
    public EntityItem dropOneItem(boolean dropAll) {
        C07PacketPlayerDigging.Action c07packetplayerdigging$action = dropAll ? C07PacketPlayerDigging.Action.DROP_ALL_ITEMS : C07PacketPlayerDigging.Action.DROP_ITEM;
        this.sendQueue.l(new C07PacketPlayerDigging(c07packetplayerdigging$action, BlockPos.ORIGIN, EnumFacing.DOWN));
        return null;
    }

    @Override
    protected void joinEntityItemWithWorld(EntityItem itemIn) {
    }

    public void cD(String message) {
        EntityPlayerSPEvent event = new EntityPlayerSPEvent(message);
        MoonClass_ah.aJ().aj().publish(event);
        if (!event.cP()) {
            message = event.message();
            this.sendQueue.l(new C01PacketChatMessage(message));
        }
    }

    public void sendChatMessage(String message) {
        this.sendQueue.l(new C01PacketChatMessage(message));
    }

    @Override
    public void swingItem() {
        super.swingItem();
        this.sendQueue.l(new C0APacketAnimation());
    }

    @Override
    public void sendPlayerAbilities() {
        this.sendQueue.l(new C16PacketClientStatus(C16PacketClientStatus.EnumState.PERFORM_RESPAWN));
    }

    @Override
    public void damageEntity(DamageSource damageSrc, float damageAmount) {
        if (!this.isEntityInvulnerable(damageSrc)) {
            this.setHealth(this.getHealth() - damageAmount);
        }
    }

    @Override
    public void respawnPlayer() {
        this.sendQueue.l(new C0DPacketCloseWindow(this.openContainer.windowId));
        this.closeScreenAndDropStack();
    }

    public void closeScreenAndDropStack() {
        this.inventory.setItemStack(null);
        super.respawnPlayer();
        this.mc.displayGuiScreen(null);
    }

    public void setPlayerSPHealth(float health) {
        if (this.hasValidHealth) {
            float f = this.getHealth() - health;
            if (f <= 0.0F) {
                this.setHealth(health);
                if (f < 0.0F) {
                    this.hurtResistantTime = this.maxHurtResistantTime / 2;
                }
            } else {
                this.lastDamage = f;
                this.setHealth(this.getHealth());
                this.hurtResistantTime = this.maxHurtResistantTime;
                this.damageEntity(DamageSource.generic, f);
                this.hurtTime = this.maxHurtTime = 10;
            }
        } else {
            this.setHealth(health);
            this.hasValidHealth = true;
        }
    }

    @Override
    public void addStat(StatBase stat, int amount) {
        if (stat != null && stat.isIndependent) {
            super.addStat(stat, amount);
        }
    }

    @Override
    public void clearItemInUse() {
        this.sendQueue.l(new C13PacketPlayerAbilities(this.capabilities));
    }

    @Override
    public boolean isSpawnForced() {
        return true;
    }

    protected void sendHorseJump() {
        this.sendQueue.l(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.RIDING_JUMP, (int)(this.getHorseJumpPower() * 100.0F)));
    }

    public void sendHorseInventory() {
        this.sendQueue.l(new C0BPacketEntityAction(this, C0BPacketEntityAction.Action.OPEN_INVENTORY));
    }

    public String getClientBrand() {
        return this.clientBrand;
    }

    public void setClientBrand(String brand) {
        this.clientBrand = brand;
    }

    public StatFileWriter getStatFileWriter() {
        return this.statWriter;
    }

    @Override
    public void addChatComponentMessage(IChatComponent chatComponent) {
        this.mc.ingameGUI.getChatGUI().printChatMessage(chatComponent);
    }

    @Override
    protected boolean pushOutOfBlocks(double x, double y, double z) {
        if (!this.noClip) {
            BlockPos blockpos = new BlockPos(x, y, z);
            double d0 = x - blockpos.getX();
            double d1 = z - blockpos.getZ();
            if (!this.isOpenBlockSpace(blockpos)) {
                byte i = -1;
                double d2 = 9999.0;
                if (this.isOpenBlockSpace(blockpos.west()) && d0 < d2) {
                    d2 = d0;
                    i = 0;
                }

                if (this.isOpenBlockSpace(blockpos.east()) && 1.0 - d0 < d2) {
                    d2 = 1.0 - d0;
                    i = 1;
                }

                if (this.isOpenBlockSpace(blockpos.north()) && d1 < d2) {
                    d2 = d1;
                    i = 4;
                }

                if (this.isOpenBlockSpace(blockpos.south()) && 1.0 - d1 < d2) {
                    d2 = 1.0 - d1;
                    i = 5;
                }

                float f = 0.1F;
                if (i == 0) {
                    this.motionX = -f;
                }

                if (i == 1) {
                    this.motionX = f;
                }

                if (i == 4) {
                    this.motionZ = -f;
                }

                if (i == 5) {
                    this.motionZ = f;
                }
            }
        }

        return false;
    }

    private boolean isOpenBlockSpace(BlockPos pos) {
        return !this.worldObj.getBlockState(pos).getBlock().isBlockNormalCube() && !this.worldObj.getBlockState(pos.up()).getBlock().isBlockNormalCube();
    }

    @Override
    public void setSprinting(boolean sprinting) {
        super.setSprinting(sprinting);
        this.sprintingTicksLeft = sprinting ? 600 : 0;
    }

    public void setXPStats(float currentXP, int maxXP, int level) {
        this.experience = currentXP;
        this.experienceTotal = maxXP;
        this.experienceLevel = level;
    }

    @Override
    public void addChatMessage(IChatComponent component) {
        this.mc.ingameGUI.getChatGUI().printChatMessage(component);
    }

    @Override
    public boolean canCommandSenderUseCommand(int permLevel, String commandName) {
        return permLevel <= 0;
    }

    @Override
    public BlockPos getPosition() {
        return new BlockPos(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5);
    }

    @Override
    public void playSound(String name, float volume, float pitch) {
        this.worldObj.playSound(this.posX, this.posY, this.posZ, name, volume, pitch, false);
    }

    @Override
    public boolean isServerWorld() {
        return true;
    }

    public boolean isRidingHorse() {
        return this.ridingEntity != null && this.ridingEntity instanceof EntityHorse && ((EntityHorse)this.ridingEntity).isHorseTame();
    }

    public float getHorseJumpPower() {
        return this.horseJumpPower;
    }

    @Override
    public void openEditSign(TileEntitySign signTile) {
        this.mc.displayGuiScreen(new GuiEditSign(signTile));
    }

    @Override
    public void openEditCommandBlock(CommandBlockLogic cmdBlockLogic) {
        this.mc.displayGuiScreen(new GuiCommandBlock(cmdBlockLogic));
    }

    @Override
    public void displayGUIBook(ItemStack bookStack) {
        Item item = bookStack.getItem();
        if (item == Items.writable_book) {
            this.mc.displayGuiScreen(new GuiScreenBook(this, bookStack, true));
        }
    }

    @Override
    public void displayGUIChest(IInventory chestInventory) {
        String s = chestInventory instanceof IInteractionObject ? ((IInteractionObject)chestInventory).getGuiID() : "minecraft:container";
        if ("minecraft:chest".equals(s)) {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, chestInventory));
        } else if ("minecraft:hopper".equals(s)) {
            this.mc.displayGuiScreen(new GuiHopper(this.inventory, chestInventory));
        } else if ("minecraft:furnace".equals(s)) {
            this.mc.displayGuiScreen(new GuiFurnace(this.inventory, chestInventory));
        } else if ("minecraft:brewing_stand".equals(s)) {
            this.mc.displayGuiScreen(new GuiBrewingStand(this.inventory, chestInventory));
        } else if ("minecraft:beacon".equals(s)) {
            this.mc.displayGuiScreen(new GuiBeacon(this.inventory, chestInventory));
        } else if (!"minecraft:dispenser".equals(s) && !"minecraft:dropper".equals(s)) {
            this.mc.displayGuiScreen(new GuiChest(this.inventory, chestInventory));
        } else {
            this.mc.displayGuiScreen(new GuiDispenser(this.inventory, chestInventory));
        }
    }

    @Override
    public void displayGUIHorse(EntityHorse horse, IInventory horseInventory) {
        this.mc.displayGuiScreen(new GuiScreenHorseInventory(this.inventory, horseInventory, horse));
    }

    @Override
    public void displayGui(IInteractionObject guiOwner) {
        String s = guiOwner.getGuiID();
        if ("minecraft:crafting_table".equals(s)) {
            this.mc.displayGuiScreen(new GuiCrafting(this.inventory, this.worldObj));
        } else if ("minecraft:enchanting_table".equals(s)) {
            this.mc.displayGuiScreen(new GuiEnchantment(this.inventory, this.worldObj, guiOwner));
        } else if ("minecraft:anvil".equals(s)) {
            this.mc.displayGuiScreen(new GuiRepair(this.inventory, this.worldObj));
        }
    }

    @Override
    public void displayVillagerTradeGui(IMerchant villager) {
        this.mc.displayGuiScreen(new GuiMerchant(this.inventory, villager, this.worldObj));
    }

    @Override
    public void onEnchantmentCritical(Entity entityHit) {
        this.mc.effectRenderer.emitParticleAtEntity(entityHit, EnumParticleTypes.CRIT);
    }

    @Override
    public void collideWithPlayer(Entity entityHit) {
        this.mc.effectRenderer.emitParticleAtEntity(entityHit, EnumParticleTypes.CRIT_MAGIC);
    }

    @Override
    public boolean canRenderOnFire() {
        boolean flag = this.movementInput != null && this.movementInput.sneak;
        return flag && !this.sleeping;
    }

    @Override
    public void sendEnterCombat() {
        super.sendEnterCombat();
        if (this.isCurrentViewEntity()) {
            this.moveStrafing = this.movementInput.moveStrafe;
            this.moveForward = this.movementInput.moveForward;
            this.isJumping = this.movementInput.jump;
            this.prevRenderArmYaw = this.renderArmYaw;
            this.prevRenderArmPitch = this.renderArmPitch;
            this.renderArmPitch = (float)(this.renderArmPitch + (this.rotationPitch - this.renderArmPitch) * 0.5);
            this.renderArmYaw = (float)(this.renderArmYaw + (this.rotationYaw - this.renderArmYaw) * 0.5);
        }
    }

    protected boolean isCurrentViewEntity() {
        return this.mc.getRenderViewEntity() == this;
    }

    @Override
    public void onLivingUpdate() {
        if (this.sprintingTicksLeft > 0) {
            this.sprintingTicksLeft--;
            if (this.sprintingTicksLeft == 0) {
                this.setSprinting(false);
            }
        }

        if (this.sprintToggleTimer > 0) {
            this.sprintToggleTimer--;
        }

        this.prevTimeInPortal = this.timeInPortal;
        if (this.inPortal) {
            if (this.mc.currentScreen != null && !this.mc.currentScreen.doesGuiPauseGame()) {
                this.mc.displayGuiScreen(null);
            }

            if (this.timeInPortal == 0.0F) {
                this.mc.getSoundHandler().playSound(PositionedSoundRecord.create(new ResourceLocation("portal.trigger"), this.rand.nextFloat() * 0.4F + 0.8F));
            }

            this.timeInPortal += 0.0125F;
            if (this.timeInPortal >= 1.0F) {
                this.timeInPortal = 1.0F;
            }

            this.inPortal = false;
        } else if (this.isPotionActive(Potion.confusion) && this.getActivePotionEffect(Potion.confusion).getDuration() > 60) {
            this.timeInPortal += 0.006666667F;
            if (this.timeInPortal > 1.0F) {
                this.timeInPortal = 1.0F;
            }
        } else {
            if (this.timeInPortal > 0.0F) {
                this.timeInPortal -= 0.05F;
            }

            if (this.timeInPortal < 0.0F) {
                this.timeInPortal = 0.0F;
            }
        }

        if (this.timeUntilPortal > 0) {
            this.timeUntilPortal--;
        }

        boolean flag = this.movementInput.jump;
        boolean flag1 = this.movementInput.sneak;
        float f = 0.8F;
        boolean flag2 = this.movementInput.moveForward >= f;
        this.movementInput.updatePlayerMoveState();
        if (this.isUsingItem() && !this.isRiding()) {
            gtEvent2 slowDownEvent = new gtEvent2(gtEvent2.SneakingType.ITEM);
            MoonClass_ah.aJ().aj().publish(slowDownEvent);
            if (!slowDownEvent.cP()) {
                this.movementInput.moveStrafe *= 0.2F;
                this.movementInput.moveForward *= 0.2F;
                this.sprintToggleTimer = 0;
            }
        }

        this.pushOutOfBlocks(this.posX - this.width * 0.35, this.getCollisionBoundingBox().minY + 0.5, this.posZ + this.width * 0.35);
        this.pushOutOfBlocks(this.posX - this.width * 0.35, this.getCollisionBoundingBox().minY + 0.5, this.posZ - this.width * 0.35);
        this.pushOutOfBlocks(this.posX + this.width * 0.35, this.getCollisionBoundingBox().minY + 0.5, this.posZ - this.width * 0.35);
        this.pushOutOfBlocks(this.posX + this.width * 0.35, this.getCollisionBoundingBox().minY + 0.5, this.posZ + this.width * 0.35);
        boolean flag3 = this.getFoodStats().getFoodLevel() > 6.0F || this.capabilities.allowFlying;
        float prevMoveForward = this.movementInput.moveForward;
        if (this.stopEntityOnAttack) {
            this.movementInput.moveForward = 0.0F;
        }

        if (this.onGround
            && !flag1
            && !flag2
            && this.movementInput.moveForward >= f
            && !this.getAlwaysRenderNameTagForRender()
            && flag3
            && !this.isUsingItem()
            && !this.isPotionActive(Potion.blindness)) {
            if (this.sprintToggleTimer <= 0 && !this.mc.gameSettings.keyBindSprint.isKeyDown()) {
                this.sprintToggleTimer = 7;
            } else {
                this.setSprinting(true);
            }
        }

        if (this.moduleSprint == null) {
            this.moduleSprint = MoonClass_ah.aJ().ak().f(SprintModule.class);
        }

        EntityPlayerSPOnLivingUpdateEvent livingUpdateEvent = new EntityPlayerSPOnLivingUpdateEvent(this.movementInput.moveForward);
        MoonClass_ah.aJ().aj().publish(livingUpdateEvent);
        boolean omniSprint = this.moduleSprint.cT() && this.moduleSprint.getJy().value();
        if (!omniSprint) {
            if (!this.getAlwaysRenderNameTagForRender()
                && flag3
                && livingUpdateEvent.cZ() >= f
                && !this.isUsingItem()
                && !this.isPotionActive(Potion.blindness)
                && this.mc.gameSettings.keyBindSprint.isKeyDown()) {
                this.setSprinting(true);
            }

            if (this.getAlwaysRenderNameTagForRender() && (livingUpdateEvent.cZ() < f || this.isCollidedHorizontally || !flag3)) {
                this.setSprinting(false);
            }
        } else {
            if (!this.getAlwaysRenderNameTagForRender()
                && flag3
                && this.isMoving()
                && !this.isUsingItem()
                && !this.isPotionActive(Potion.blindness)
                && this.mc.gameSettings.keyBindSprint.isKeyDown()
                && !this.canRenderOnFire()) {
                this.setSprinting(true);
            }

            if (this.getAlwaysRenderNameTagForRender() && (this.isCollidedHorizontally || !this.isMoving()) || !flag3 || this.canRenderOnFire()) {
                this.setSprinting(false);
            }
        }

        if (this.stopEntityOnAttack) {
            this.movementInput.moveForward = prevMoveForward;
            this.stopEntityOnAttack = false;
        }

        if (this.capabilities.allowFlying) {
            if (this.mc.playerController.isSpectatorMode()) {
                if (!this.capabilities.isFlying) {
                    this.capabilities.isFlying = true;
                    this.clearItemInUse();
                }
            } else if (!flag && this.movementInput.jump) {
                if (this.flyToggleTimer == 0) {
                    this.flyToggleTimer = 7;
                } else {
                    this.capabilities.isFlying = !this.capabilities.isFlying;
                    this.clearItemInUse();
                    this.flyToggleTimer = 0;
                }
            }
        }

        if (this.capabilities.isFlying && this.isCurrentViewEntity()) {
            if (this.movementInput.sneak) {
                this.motionY = this.motionY - this.capabilities.getFlySpeed() * 3.0F;
            }

            if (this.movementInput.jump) {
                this.motionY = this.motionY + this.capabilities.getFlySpeed() * 3.0F;
            }
        }

        if (this.isRidingHorse()) {
            if (this.horseJumpPowerCounter < 0) {
                this.horseJumpPowerCounter++;
                if (this.horseJumpPowerCounter == 0) {
                    this.horseJumpPower = 0.0F;
                }
            }

            if (flag && !this.movementInput.jump) {
                this.horseJumpPowerCounter = -10;
                this.sendHorseJump();
            } else if (!flag && this.movementInput.jump) {
                this.horseJumpPowerCounter = 0;
                this.horseJumpPower = 0.0F;
            } else if (flag) {
                this.horseJumpPowerCounter++;
                if (this.horseJumpPowerCounter < 10) {
                    this.horseJumpPower = this.horseJumpPowerCounter * 0.1F;
                } else {
                    this.horseJumpPower = 0.8F + 2.0F / (this.horseJumpPowerCounter - 9) * 0.1F;
                }
            }
        } else {
            this.horseJumpPower = 0.0F;
        }

        super.onLivingUpdate();
        if (this.onGround && this.capabilities.isFlying && !this.mc.playerController.isSpectatorMode()) {
            this.capabilities.isFlying = false;
            this.clearItemInUse();
        }
    }

    public boolean isMoving() {
        return this.mc.gameSettings.keyBindForward.isKeyDown()
            || this.mc.gameSettings.keyBindLeft.isKeyDown()
            || this.mc.gameSettings.keyBindRight.isKeyDown()
            || this.mc.gameSettings.keyBindBack.isKeyDown();
    }
}
