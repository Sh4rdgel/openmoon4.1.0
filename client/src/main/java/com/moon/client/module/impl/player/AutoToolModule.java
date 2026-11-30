package com.moon.client.module.impl.player;

import com.moon.client.event.impl.InventoryPlayerAkqEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.RenderPlayerSetModelVisibilitiesEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.events.subscription.Subscribe;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldSettings;

public class AutoToolModule extends Module {
    public static final int la = 36;
    public static final int lb = 45;
    private final MoonClass_yk_yp lc = MoonClass_yk_yp.bj("silent").b("Silent", false).yK();
    private BlockPos ld;
    private boolean le = false;
    private static int lf = -1;
    private int lg = lf;

    public AutoToolModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Override
    public void disable() {
        this.lg = lf;
    }

    @Override
    public void dW() {
        this.ld = null;
        this.lg = lf;
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && eb.thePlayer != null && eb.thePlayer.ticksExisted <= 2) {
            this.lg = lf;
        }
    }

    @Subscribe
    public void a(InventoryPlayerAkqEvent event) {
        if (this.lc.value() && this.lg != lf && eb.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
            event.currentItem(this.lg);
        }
    }

    @Subscribe
    public void a(RenderPlayerSetModelVisibilitiesEvent event) {
        if (this.lc.value() && this.lg != lf && eb.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
            event.de(this.lg);
        }
    }

    @Subscribe
    public void a(MinecraftRunTickEvent event) {
        if (this.lc.value() && eb.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE && this.lg != lf) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dC()) {
            if (event.dD() instanceof C07PacketPlayerDigging diggingPacket && eb.playerController.getCurrentGameType() != WorldSettings.GameType.CREATIVE) {
                if (diggingPacket.getStatus() == C07PacketPlayerDigging.Action.START_DESTROY_BLOCK) {
                    this.a(event, diggingPacket);
                } else {
                    this.b(event, diggingPacket);
                }
            }
        }
    }

    private void a(NetHandlerPlayClientEvent event, C07PacketPlayerDigging packet) {
        this.ld = packet.getPosition();
        this.lg = eb.thePlayer.inventory.currentItem;
        if (!eb.thePlayer.capabilities.isCreativeMode) {
            BlockPos targetPos = packet.getPosition();
            if (targetPos != null) {
                int bestSlot = this.a(targetPos);
                eb.thePlayer.itemSearch.w(bestSlot);
                eb.playerController.syncCurrentPlayItem();
            }
        }
    }

    private void b(NetHandlerPlayClientEvent event, C07PacketPlayerDigging packet) {
        this.ld = null;
        event.cP(true);
        eb.thePlayer.sendQueue.addToSendQueue(packet);
        eb.thePlayer.itemSearch.w(this.lg);
        this.lg = lf;
    }

    public void hE() {
        this.ld = null;
        eb.thePlayer.itemSearch.w(this.lg);
        this.lg = lf;
    }

    private int a(BlockPos pos) {
        int bestSlot = eb.thePlayer.inventory.currentItem;
        Block block = eb.theWorld.getBlockState(pos).getBlock();
        if (block == null) {
            return bestSlot;
        }

        float bestSpeed = 1.0F;

        for (int slotIndex = 36; slotIndex < 45; slotIndex++) {
            ItemStack stack = eb.thePlayer.inventoryContainer.getSlot(slotIndex).getStack();
            if (stack != null) {
                float breakSpeed = stack.getItem().getStrVsBlock(stack, block);
                if (breakSpeed > bestSpeed) {
                    bestSlot = slotIndex - 36;
                    bestSpeed = breakSpeed;
                }
            }
        }

        return bestSlot;
    }
}
