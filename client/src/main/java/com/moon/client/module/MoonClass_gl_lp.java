package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.player.NoFallModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;

public class MoonClass_gl_lp extends MoonClass_gl<NoFallModule> {
    public MoonClass_gl_lp() {
        super(NoFallModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && ek.thePlayer.fallDistance >= 2.0F) {
            double snappedY = Math.round(event.y() / 0.25) * 0.25;
            BlockPos playerPos = new BlockPos(ek.thePlayer.posX, ek.thePlayer.posY, ek.thePlayer.posZ);
            ItemStack stoneStack = new ItemStack(Item.getItemFromBlock(Blocks.stone));
            ek.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(playerPos, 1, stoneStack, 0.5F, 0.5F, 0.5F));
            ek.thePlayer.sendQueue.l(new C03PacketPlayer.C04PacketPlayerPosition(event.x(), snappedY, event.z(), true));
            event.cP(true);
        }
    }
}
