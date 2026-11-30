package com.moon.client.script.api;

import com.moon.client.util.MoonClass_ace;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_aco;
import com.moon.client.util.MoonClass_act;
import com.moon.client.util.Vec3f;
import com.moon.scripting.api.enums.ClientStatusActions;
import com.moon.scripting.api.enums.DiggingActions;
import com.moon.scripting.api.enums.EntityAction;
import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.enums.HitType;
import com.moon.scripting.api.enums.InteractActions;
import com.moon.scripting.api.functions.PlayerFunctions;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.RayCastResult;
import com.moon.scripting.api.types.Vec2f;
import com.moon.scripting.api.types.Vec3d;
import com.moon.scripting.api.types.Vec3i;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.luaj.vm2.LuaTable;

public class PlayerFunctionsImpl implements PlayerFunctions {
    private static final Minecraft Ou = Minecraft.getMinecraft();

    @Override
    public void jump() {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.jump();
        }
    }

    @Override
    public void left_click() {
        if (Ou.thePlayer != null) {
            int attackKeyCode = Ou.gameSettings.keyBindAttack.getKeyCode();
            KeyBinding.setKeyBindState(attackKeyCode, true);
            KeyBinding.onTick(attackKeyCode);
            KeyBinding.setKeyBindState(attackKeyCode, false);
            KeyBinding.onTick(attackKeyCode);
        }
    }

    @Override
    public void right_click() {
        if (Ou.thePlayer != null) {
            int useKeyCode = Ou.gameSettings.keyBindUseItem.getKeyCode();
            KeyBinding.setKeyBindState(useKeyCode, true);
            KeyBinding.setKeyBindState(useKeyCode, false);
            KeyBinding.onTick(useKeyCode);
        }
    }

    @Override
    public void swing_item() {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.swingItem();
        }
    }

    @Override
    public void use_item() {
        if (Ou.thePlayer != null) {
            ItemStack currentItem = Ou.thePlayer.inventory.getCurrentItem();
            if (currentItem != null && Ou.playerController.sendUseItem(Ou.thePlayer, Ou.theWorld, currentItem)) {
                Ou.entityRenderer.itemRenderer.resetEquippedProgress2();
            }
        }
    }

    @Override
    public boolean is_on_edge() {
        if (Ou.thePlayer == null) {
            return false;
        }

        if (!Ou.thePlayer.onGround) {
            return false;
        }

        BlockPos belowPos = new BlockPos(Ou.thePlayer.posX, Ou.thePlayer.posY - 0.5, Ou.thePlayer.posZ);
        return Ou.theWorld.isAirBlock(belowPos);
    }

    @Override
    public Vec2f get_input() {
        return Ou.thePlayer == null ? null : new Vec2f(Ou.thePlayer.moveForward, Ou.thePlayer.moveStrafing);
    }

    @Override
    public float get_yaw() {
        return Ou.thePlayer == null ? 0.0F : Ou.thePlayer.rotationYaw;
    }

    @Override
    public float get_pitch() {
        return Ou.thePlayer == null ? 0.0F : Ou.thePlayer.rotationPitch;
    }

    @Override
    public float get_prev_yaw() {
        return Ou.thePlayer == null ? 0.0F : Ou.thePlayer.prevRotationYaw;
    }

    @Override
    public float get_prev_pitch() {
        return Ou.thePlayer == null ? 0.0F : Ou.thePlayer.prevRotationPitch;
    }

    @Override
    public double get_motion_x() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.motionX;
    }

    @Override
    public double get_motion_y() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.motionY;
    }

    @Override
    public double get_motion_z() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.motionZ;
    }

    @Override
    public Vec3d get_motion() {
        return Ou.thePlayer == null ? null : new Vec3d(Ou.thePlayer.motionX, Ou.thePlayer.motionY, Ou.thePlayer.motionZ);
    }

    @Override
    public double get_position_x() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.posX;
    }

    @Override
    public double get_position_y() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.posY;
    }

    @Override
    public double get_position_z() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.posZ;
    }

    @Override
    public Vec3d get_position() {
        return Ou.thePlayer == null ? null : new Vec3d(Ou.thePlayer.posX, Ou.thePlayer.posY, Ou.thePlayer.posZ);
    }

    @Override
    public double get_prev_position_x() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.prevPosX;
    }

    @Override
    public double get_prev_position_y() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.prevPosY;
    }

    @Override
    public double get_prev_position_z() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.prevPosZ;
    }

    @Override
    public Vec3d get_prev_position() {
        return Ou.thePlayer == null ? null : new Vec3d(Ou.thePlayer.prevPosX, Ou.thePlayer.prevPosY, Ou.thePlayer.prevPosZ);
    }

    @Override
    public boolean is_moving() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isMoving();
    }

    @Override
    public boolean is_on_ground() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.onGround;
    }

    @Override
    public boolean is_sprinting() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.getAlwaysRenderNameTagForRender();
    }

    @Override
    public boolean is_using_item() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isUsingItem();
    }

    @Override
    public boolean is_blocking() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isUsingItem();
    }

    @Override
    public boolean is_in_water() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.canTriggerWalking();
    }

    @Override
    public boolean is_in_lava() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isInLava();
    }

    @Override
    public boolean is_burning() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isBurning();
    }

    @Override
    public boolean is_sneaking() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.canRenderOnFire();
    }

    @Override
    public boolean is_in_cobweb() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isInWeb();
    }

    @Override
    public boolean is_dead() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isDead;
    }

    @Override
    public boolean is_riding() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isRiding();
    }

    @Override
    public boolean is_on_ladder() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isOnLadder();
    }

    @Override
    public boolean collided_vertically() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isCollidedVertically;
    }

    @Override
    public boolean collided_horizontally() {
        return Ou.thePlayer == null ? false : Ou.thePlayer.isCollidedHorizontally;
    }

    @Override
    public int get_ticks_existed() {
        return Ou.thePlayer == null ? 0 : Ou.thePlayer.ticksExisted;
    }

    @Override
    public double get_speed() {
        return Ou.thePlayer == null ? 0.0 : MoonClass_acn.Ec();
    }

    @Override
    public double get_base_move_speed() {
        return Ou.thePlayer == null ? 0.0 : MoonClass_acn.hz();
    }

    @Override
    public double get_fall_distance() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.fallDistance;
    }

    @Override
    public double get_health() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.getHealth();
    }

    @Override
    public double get_max_health() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.getMaxHealth();
    }

    @Override
    public double get_absorption() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.getAIMoveSpeed();
    }

    @Override
    public double get_food_amount() {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.getFoodStats().getFoodLevel();
    }

    @Override
    public int get_hurt_time() {
        return Ou.thePlayer == null ? 0 : Ou.thePlayer.hurtTime;
    }

    @Override
    public int get_held_item_slot() {
        return Ou.thePlayer == null ? 0 : Ou.thePlayer.inventory.currentItem;
    }

    @Override
    public String get_name() {
        return Ou.thePlayer == null ? null : Ou.thePlayer.getName();
    }

    @Override
    public int get_id() {
        return Ou.thePlayer == null ? 0 : Ou.thePlayer.getMaxFallHeight();
    }

    @Override
    public Facing get_facing() {
        return Ou.thePlayer == null ? Facing.UP : Facing.values()[Ou.thePlayer.getHorizontalFacing().ordinal()];
    }

    @Override
    public RayCastResult get_mouse_over() {
        MovingObjectPosition mouseOver = Ou.objectMouseOver;
        if (mouseOver == null) {
            return null;
        }

        BlockPos blockPos = mouseOver.getBlockPos();
        Vec3 hitVec = mouseOver.hitVec;
        if (blockPos == null) {
            blockPos = new BlockPos(0, 0, 0);
        }

        if (hitVec == null) {
            hitVec = new Vec3(0.0, 0.0, 0.0);
        }

        return new RayCastResult(
            HitType.values()[mouseOver.typeOfHit == null ? 0 : mouseOver.typeOfHit.ordinal()],
            Facing.values()[mouseOver.sideHit == null ? 0 : mouseOver.sideHit.ordinal()],
            new Vec3i(blockPos.getX(), blockPos.getY(), blockPos.getZ()),
            new Vec3d(hitVec.xCoord, hitVec.yCoord, hitVec.zCoord),
            mouseOver.entityHit == null ? 0 : mouseOver.entityHit.getMaxFallHeight()
        );
    }

    @Override
    public Potion[] get_active_effects() {
        if (Ou.thePlayer == null) {
            return new Potion[0];
        }

        Map activePotions = Ou.thePlayer.getActivePotionsMap();
        Potion[] effects = new Potion[activePotions.size()];
        int index = 0;

        for (Integer potionId : (Iterable<Integer>)(Object)activePotions.keySet()) {
            effects[index] = this.get_effect(potionId);
            index++;
        }

        return effects;
    }

    @Override
    public boolean has_effect(int potionId) {
        return Ou.thePlayer == null ? false : Ou.thePlayer.getActivePotionsMap().get(potionId) != null;
    }

    @Override
    public Potion get_effect(int potionId) {
        if (Ou.thePlayer == null) {
            return null;
        }

        PotionEffect effect = Ou.thePlayer.getActivePotionsMap().get(potionId);
        if (effect == null) {
            return null;
        }

        net.minecraft.potion.Potion mcPotion = net.minecraft.potion.Potion.potionTypes[effect.getAmplifier()];
        Potion potion = new Potion();
        potion.id = effect.getAmplifier();
        potion.amplifier = effect.deincrementDuration();
        potion.duration = effect.getDuration();
        potion.color = mcPotion.getLiquidColor();
        potion.name = mcPotion.getName();
        potion.bad_effect = mcPotion.isInstant();
        return potion;
    }

    @Override
    public void set_speed(LuaTable motionTable, double speed) {
        if (Ou.thePlayer != null) {
            float yawRad = MoonClass_acn.Ed();
            motionTable.set("x", (double)(-Math.sin(yawRad) * speed));
            motionTable.set("z", (double)(Math.cos(yawRad) * speed));
        }
    }

    @Override
    public void set_motion_speed(double speed) {
        if (Ou.thePlayer != null) {
            MoonClass_acn.b(speed);
        }
    }

    @Override
    public boolean place_block(int slot, Vec3i pos, Vec3d hitVec, Facing facing) {
        return Ou.thePlayer == null
            ? false
            : Ou.playerController
                .onPlayerRightClick(
                    Ou.thePlayer,
                    Ou.theWorld,
                    Ou.thePlayer.inventory.getStackInSlot(slot),
                    new BlockPos(pos.x, pos.y, hitVec.z),
                    EnumFacing.values()[facing.ordinal()],
                    new Vec3(hitVec.x, hitVec.y, hitVec.z)
                );
    }

    @Override
    public RayCastResult ray_cast(float yaw, float pitch, float distance) {
        if (Ou.thePlayer == null) {
            return null;
        }

        MovingObjectPosition rayTrace = MoonClass_act.h(yaw, pitch, distance, 1.0F);
        if (rayTrace == null) {
            return null;
        }

        BlockPos blockPos = rayTrace.getBlockPos();
        Vec3 hitVec = rayTrace.hitVec;
        if (blockPos == null) {
            blockPos = new BlockPos(0, 0, 0);
        }

        if (hitVec == null) {
            hitVec = new Vec3(0.0, 0.0, 0.0);
        }

        return new RayCastResult(
            HitType.values()[rayTrace.typeOfHit == null ? 0 : rayTrace.typeOfHit.ordinal()],
            Facing.values()[rayTrace.sideHit == null ? 0 : rayTrace.sideHit.ordinal()],
            new Vec3i(blockPos.getX(), blockPos.getY(), blockPos.getZ()),
            new Vec3d(hitVec.xCoord, hitVec.yCoord, hitVec.zCoord),
            rayTrace.entityHit == null ? 0 : rayTrace.entityHit.getMaxFallHeight()
        );
    }

    @Override
    public void set_yaw(float yaw) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.rotationYaw = yaw;
        }
    }

    @Override
    public void set_pitch(float pitch) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.rotationPitch = pitch;
        }
    }

    @Override
    public void set_held_item(int slot) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.inventory.currentItem = slot;
            Ou.playerController.syncCurrentPlayItem();
        }
    }

    @Override
    public void set_sprinting(boolean sprinting) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.setSprinting(sprinting);
        }
    }

    @Override
    public void set_motion_x(double x) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.motionX = x;
        }
    }

    @Override
    public void set_motion_y(double y) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.motionY = y;
        }
    }

    @Override
    public void set_motion_z(double z) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.motionZ = z;
        }
    }

    @Override
    public void set_motion(Vec3d motion) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.motionX = motion.x;
            Ou.thePlayer.motionY = motion.y;
            Ou.thePlayer.motionZ = motion.z;
        }
    }

    @Override
    public void set_position(Vec3d position) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.setPosition(position.x, position.y, position.z);
        }
    }

    @Override
    public void set_position_and_update(Vec3d position) {
        if (Ou.thePlayer != null) {
            Ou.thePlayer.setPositionAndUpdate(position.x, position.y, position.z);
        }
    }

    @Override
    public void set_sneaking(boolean sneaking) {
        if (Ou.currentScreen == null) {
            int sneakKeyCode = Ou.gameSettings.keyBindSneak.getKeyCode();
            KeyBinding.setKeyBindState(sneakKeyCode, sneaking);
        }
    }

    @Override
    public void send_packet(int packetId, Object... args) {
        switch (packetId) {
            case 0:
                if (args.length == 1) {
                    int keepAliveKey = MoonClass_aco.r(args[0]);
                    Ou.thePlayer.sendQueue.l(new C00PacketKeepAlive(keepAliveKey));
                } else {
                    this.n(args.length, 1);
                }
            case 1:
            case 12:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                break;
            case 2:
                if (args.length == 2) {
                    int entityId = MoonClass_aco.r(args[0]);
                    Object interactArg = args[1];
                    if (interactArg instanceof InteractActions interactAction) {
                        C02PacketUseEntity.Action packetAction = C02PacketUseEntity.Action.values()[interactAction.ordinal()];
                        Ou.thePlayer.sendQueue.l(new C02PacketUseEntity(entityId, packetAction));
                    } else if (interactArg instanceof Vec3d hitVec) {
                        Ou.thePlayer.sendQueue.l(new C02PacketUseEntity(entityId, new Vec3(hitVec.x, hitVec.y, hitVec.z)));
                    }
                } else {
                    this.n(args.length, 2);
                }
                break;
            case 3:
                if (args.length == 1) {
                    boolean onGround = (Boolean)args[0];
                    Ou.thePlayer.sendQueue.l(new C03PacketPlayer(onGround));
                } else {
                    this.n(args.length, 1);
                }
                break;
            case 4:
                if (args.length == 4) {
                    double posX = MoonClass_aco.p(args[0]);
                    double posY = MoonClass_aco.p(args[1]);
                    double posZ = MoonClass_aco.p(args[2]);
                    boolean posOnGround = (Boolean)args[3];
                    Ou.thePlayer.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(posX, posY, posZ, posOnGround));
                } else {
                    this.n(args.length, 4);
                }
                break;
            case 5:
                if (args.length == 3) {
                    float lookYaw = MoonClass_aco.q(args[0]);
                    float lookPitch = MoonClass_aco.q(args[1]);
                    boolean lookOnGround = (Boolean)args[2];
                    Ou.thePlayer.sendQueue.l(new C03PacketPlayer.C05PacketPlayerLook(lookYaw, lookPitch, lookOnGround));
                } else {
                    this.n(args.length, 3);
                }
                break;
            case 6:
                if (args.length == 6) {
                    double posLookX = MoonClass_aco.p(args[0]);
                    double posLookY = MoonClass_aco.p(args[1]);
                    double posLookZ = MoonClass_aco.p(args[2]);
                    float posLookYaw = MoonClass_aco.q(args[3]);
                    float posLookPitch = MoonClass_aco.q(args[4]);
                    boolean posLookOnGround = (Boolean)args[5];
                    Ou.thePlayer.sendQueue.l(new C03PacketPlayer.C06PacketPlayerPosLook(posLookX, posLookY, posLookZ, posLookYaw, posLookPitch, posLookOnGround));
                } else {
                    this.n(args.length, 6);
                }
                break;
            case 7:
                if (args.length == 3) {
                    DiggingActions digAction = (DiggingActions)args[0];
                    Vec3i digPos = (Vec3i)args[1];
                    Facing digFacing = (Facing)args[2];
                    Ou.thePlayer
                        .sendQueue
                        .l(
                            new C07PacketPlayerDigging(
                                C07PacketPlayerDigging.Action.values()[digAction.ordinal()],
                                new BlockPos(digPos.x, digPos.y, digPos.z),
                                EnumFacing.values()[digFacing.ordinal()]
                            )
                        );
                } else {
                    this.n(args.length, 3);
                }
                break;
            case 8:
                if (args.length == 6) {
                    Vec3i placePos = (Vec3i)args[0];
                    int placedDirection = MoonClass_aco.r(args[1]);
                    int placeSlot = MoonClass_aco.r(args[2]);
                    float facingX = MoonClass_aco.q(args[3]);
                    float facingY = MoonClass_aco.q(args[4]);
                    float facingZ = MoonClass_aco.q(args[5]);
                    Ou.thePlayer
                        .sendQueue
                        .l(
                            new C08PacketPlayerBlockPlacement(
                                new BlockPos(placePos.x, placePos.y, placePos.z),
                                placedDirection,
                                placeSlot == -1 ? null : Ou.thePlayer.inventory.getStackInSlot(placeSlot),
                                facingX,
                                facingY,
                                facingZ
                            )
                        );
                } else {
                    this.n(args.length, 6);
                }
                break;
            case 9:
                if (args.length == 0) {
                    Ou.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange());
                } else if (args.length == 1) {
                    int heldSlot = MoonClass_aco.r(args[0]);
                    Ou.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(heldSlot));
                } else {
                    this.n(args.length, 1);
                }
                break;
            case 10:
                if (args.length == 0) {
                    Ou.thePlayer.sendQueue.l(new C0APacketAnimation());
                } else {
                    this.n(args.length, 0);
                }
                break;
            case 11:
                if (args.length == 2) {
                    int actionEntityId = MoonClass_aco.r(args[0]);
                    EntityAction entityAction = (EntityAction)args[1];
                    Ou.thePlayer
                        .sendQueue
                        .l(new C0BPacketEntityAction(Ou.theWorld.getEntityByID(actionEntityId), C0BPacketEntityAction.Action.values()[entityAction.ordinal()]));
                } else if (args.length == 3) {
                    int auxEntityId = MoonClass_aco.r(args[0]);
                    EntityAction auxEntityAction = (EntityAction)args[1];
                    int auxData = MoonClass_aco.r(args[2]);
                    Ou.thePlayer
                        .sendQueue
                        .l(new C0BPacketEntityAction(Ou.theWorld.getEntityByID(auxEntityId), C0BPacketEntityAction.Action.values()[auxEntityAction.ordinal()], auxData));
                } else {
                    this.n(args.length, 2);
                }
                break;
            case 13:
                if (args.length == 1) {
                    int closeWindowId = MoonClass_aco.r(args[0]);
                    Ou.thePlayer.sendQueue.l(new C0DPacketCloseWindow(closeWindowId));
                } else {
                    this.n(args.length, 1);
                }
                break;
            case 15:
                if (args.length == 3) {
                    int transactionWindowId = MoonClass_aco.r(args[0]);
                    short uid = MoonClass_aco.s(args[1]);
                    boolean accepted = (Boolean)args[2];
                    Ou.thePlayer.sendQueue.l(new C0FPacketConfirmTransaction(transactionWindowId, uid, accepted));
                } else {
                    this.n(args.length, 3);
                }
                break;
            case 22:
                if (args.length == 1) {
                    ClientStatusActions clientStatus = (ClientStatusActions)args[0];
                    Ou.thePlayer.sendQueue.l(new C16PacketClientStatus(C16PacketClientStatus.EnumState.values()[clientStatus.ordinal()]));
                } else {
                    this.n(args.length, 1);
                }
        }
    }

    @Override
    public void send_packet_no_event(int packetId, Object... args) {
        switch (packetId) {
            case 0:
                if (args.length == 1) {
                    int keepAliveKey = MoonClass_aco.r(args[0]);
                    Ou.thePlayer.sendQueue.addToSendQueue(new C00PacketKeepAlive(keepAliveKey));
                } else {
                    this.n(args.length, 1);
                }
            case 1:
            case 12:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                break;
            case 2:
                if (args.length == 2) {
                    int entityId = MoonClass_aco.r(args[0]);
                    Object interactArg = args[1];
                    if (interactArg instanceof InteractActions interactAction) {
                        C02PacketUseEntity.Action packetAction = C02PacketUseEntity.Action.values()[interactAction.ordinal()];
                        Ou.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(entityId, packetAction));
                    } else if (interactArg instanceof Vec3d hitVec) {
                        Ou.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity(entityId, new Vec3(hitVec.x, hitVec.y, hitVec.z)));
                    }
                } else {
                    this.n(args.length, 2);
                }
                break;
            case 3:
                if (args.length == 1) {
                    boolean onGround = (Boolean)args[0];
                    Ou.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer(onGround));
                } else {
                    this.n(args.length, 1);
                }
                break;
            case 4:
                if (args.length == 4) {
                    double posX = MoonClass_aco.p(args[0]);
                    double posY = MoonClass_aco.p(args[1]);
                    double posZ = MoonClass_aco.p(args[2]);
                    boolean posOnGround = (Boolean)args[3];
                    Ou.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(posX, posY, posZ, posOnGround));
                } else {
                    this.n(args.length, 4);
                }
                break;
            case 5:
                if (args.length == 3) {
                    float lookYaw = MoonClass_aco.q(args[0]);
                    float lookPitch = MoonClass_aco.q(args[1]);
                    boolean lookOnGround = (Boolean)args[2];
                    Ou.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C05PacketPlayerLook(lookYaw, lookPitch, lookOnGround));
                } else {
                    this.n(args.length, 3);
                }
                break;
            case 6:
                if (args.length == 6) {
                    double posLookX = MoonClass_aco.p(args[0]);
                    double posLookY = MoonClass_aco.p(args[1]);
                    double posLookZ = MoonClass_aco.p(args[2]);
                    float posLookYaw = MoonClass_aco.q(args[3]);
                    float posLookPitch = MoonClass_aco.q(args[4]);
                    boolean posLookOnGround = (Boolean)args[5];
                    Ou.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(posLookX, posLookY, posLookZ, posLookYaw, posLookPitch, posLookOnGround));
                } else {
                    this.n(args.length, 6);
                }
                break;
            case 7:
                if (args.length == 3) {
                    DiggingActions digAction = (DiggingActions)args[0];
                    Vec3i digPos = (Vec3i)args[1];
                    Facing digFacing = (Facing)args[2];
                    Ou.thePlayer
                        .sendQueue
                        .addToSendQueue(
                            new C07PacketPlayerDigging(
                                C07PacketPlayerDigging.Action.values()[digAction.ordinal()],
                                new BlockPos(digPos.x, digPos.y, digPos.z),
                                EnumFacing.values()[digFacing.ordinal()]
                            )
                        );
                } else {
                    this.n(args.length, 3);
                }
                break;
            case 8:
                if (args.length == 6) {
                    Vec3i placePos = (Vec3i)args[0];
                    int placedDirection = MoonClass_aco.r(args[1]);
                    int placeSlot = MoonClass_aco.r(args[2]);
                    float facingX = MoonClass_aco.q(args[3]);
                    float facingY = MoonClass_aco.q(args[4]);
                    float facingZ = MoonClass_aco.q(args[5]);
                    Ou.thePlayer
                        .sendQueue
                        .addToSendQueue(
                            new C08PacketPlayerBlockPlacement(
                                new BlockPos(placePos.x, placePos.y, placePos.z),
                                placedDirection,
                                placeSlot == -1 ? null : Ou.thePlayer.inventory.getStackInSlot(placeSlot),
                                facingX,
                                facingY,
                                facingZ
                            )
                        );
                } else {
                    this.n(args.length, 6);
                }
                break;
            case 9:
                if (args.length == 0) {
                    Ou.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange());
                } else if (args.length == 1) {
                    int heldSlot = MoonClass_aco.r(args[0]);
                    Ou.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(heldSlot));
                } else {
                    this.n(args.length, 1);
                }
                break;
            case 10:
                if (args.length == 0) {
                    Ou.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
                } else {
                    this.n(args.length, 0);
                }
                break;
            case 11:
                if (args.length == 2) {
                    int actionEntityId = MoonClass_aco.r(args[0]);
                    EntityAction entityAction = (EntityAction)args[1];
                    Ou.thePlayer
                        .sendQueue
                        .addToSendQueue(new C0BPacketEntityAction(Ou.theWorld.getEntityByID(actionEntityId), C0BPacketEntityAction.Action.values()[entityAction.ordinal()]));
                } else if (args.length == 3) {
                    int auxEntityId = MoonClass_aco.r(args[0]);
                    EntityAction auxEntityAction = (EntityAction)args[1];
                    int auxData = MoonClass_aco.r(args[2]);
                    Ou.thePlayer
                        .sendQueue
                        .addToSendQueue(
                            new C0BPacketEntityAction(Ou.theWorld.getEntityByID(auxEntityId), C0BPacketEntityAction.Action.values()[auxEntityAction.ordinal()], auxData)
                        );
                } else {
                    this.n(args.length, 2);
                }
                break;
            case 13:
                if (args.length == 1) {
                    int closeWindowId = MoonClass_aco.r(args[0]);
                    Ou.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(closeWindowId));
                } else {
                    this.n(args.length, 1);
                }
                break;
            case 15:
                if (args.length == 3) {
                    int transactionWindowId = MoonClass_aco.r(args[0]);
                    short uid = MoonClass_aco.s(args[1]);
                    boolean accepted = (Boolean)args[2];
                    Ou.thePlayer.sendQueue.addToSendQueue(new C0FPacketConfirmTransaction(transactionWindowId, uid, accepted));
                } else {
                    this.n(args.length, 3);
                }
                break;
            case 22:
                if (args.length == 1) {
                    ClientStatusActions clientStatus = (ClientStatusActions)args[0];
                    Ou.thePlayer.sendQueue.addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus.EnumState.values()[clientStatus.ordinal()]));
                } else {
                    this.n(args.length, 1);
                }
        }
    }

    private void n(int actualSize, int expectedSize) {
        MoonClass_ace.ci("<dark_red>Invalid packet parameter size, got " + actualSize + " expected " + expectedSize + "!");
    }

    @Override
    public double distance_to(float x, float y, float z) {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.getDistanceSq(x, y, z);
    }

    @Override
    public double distance_to_vec(Vec3d pos) {
        return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.getDistanceSq(pos.x, pos.y, pos.z);
    }

    @Override
    public double distance_to_entity(int entityId) {
        Entity entity = Ou.theWorld.getEntityByID(entityId);
        if (entity == null) {
            return 0.0;
        } else {
            return Ou.thePlayer == null ? 0.0 : Ou.thePlayer.getDistanceSqToEntity(entity);
        }
    }

    @Override
    public Vec2f rotations_to(Vec3d targetPos) {
        if (Ou.thePlayer == null) {
            return null;
        }

        Vec3f eyePos = new Vec3f((float)Ou.thePlayer.posX, (float)Ou.thePlayer.posY + Ou.thePlayer.getEyeHeight(), (float)Ou.thePlayer.posZ);
        System.out.println(targetPos.x);
        Vec3f delta = new Vec3f((float)targetPos.x, (float)targetPos.y, (float)targetPos.z).sub(eyePos);
        float horizontalDist = MathHelper.sqrt_float(delta.x() * delta.x() + delta.z() * delta.z());
        float yaw = MathHelper.O(delta.z(), delta.x()) * MoonClass_acl.gz - 90.0F;
        float pitch = -MathHelper.O(delta.y(), horizontalDist) * MoonClass_acl.gz;
        return new Vec2f(yaw, MathHelper.clamp_float(pitch, -90.0F, 90.0F));
    }
}
