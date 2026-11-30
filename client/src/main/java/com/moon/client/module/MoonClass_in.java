package com.moon.client.module;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.util.MoonClass_adh;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;

@RequiredArgsConstructor
public class MoonClass_in {
    private final MoonClass_io im;
    private final MoonClass_ip in;
    @Getter
    private boolean io;
    private boolean iq;
    private boolean ir;

    public boolean gA() {
        boolean pendingRelease = this.io;
        this.io = false;
        if (pendingRelease) {
            this.ir = false;
            this.iq = false;
        }

        return pendingRelease;
    }

    public void gB() {
        this.io = true;
    }

    public void gC() {
        this.ir = true;
    }

    public void gD() {
        this.iq = true;
    }

    public void gE() {
        EntityPlayer targetPlayer = this.in.getIu();
        if (targetPlayer != null && this.iq) {
            if (targetPlayer.hurtResistantTime <= 11) {
                this.gB();
            }
        }
    }

    public void a(EntityPlayerSP player, boolean allowStationary) {
        EntityPlayer targetPlayer = this.in.getIu();
        if (player != null && targetPlayer != null) {
            MoonClass_adh serverPos = this.im.getIs();
            double clientDist = targetPlayer.getDistanceToEntity(player);
            double serverDist = targetPlayer.getDistance(serverPos.getX(), serverPos.getY(), serverPos.getZ());
            boolean holdBacktrack = allowStationary && player.onGround && player.posY == player.lastTickPosY && Math.abs(clientDist - serverDist) <= 1.0 && !this.ir && clientDist <= 6.5;
            if (clientDist > serverDist && !holdBacktrack) {
                this.gB();
            }
        }
    }
}
