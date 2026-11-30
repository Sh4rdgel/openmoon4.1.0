package com.moon.client.script;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S48PacketResourcePackSend;

public class MoonClass_ww {
    private static final Map<Class<? extends Packet<?>>, MoonClass_wv<? extends Packet<?>>> OE = new HashMap<>();

    public static <T extends Packet<?>> MoonClass_wv<T> h(Class<T> packetClass) {
        return (MoonClass_wv<T>)(!OE.containsKey(packetClass) ? null : OE.get(packetClass));
    }

    private static void a(Class<? extends Packet<?>> packetClass, MoonClass_wv<? extends Packet<?>> adapter) {
        OE.put(packetClass, adapter);
    }

    static {
        a(C00PacketKeepAlive.class, new MoonClass_wv_xe(C00PacketKeepAlive.class));
        a(C03PacketPlayer.class, new MoonClass_wv_xh(C03PacketPlayer.class));
        a(C03PacketPlayer.C04PacketPlayerPosition.class, new MoonClass_wv_xi(C03PacketPlayer.C04PacketPlayerPosition.class));
        a(C03PacketPlayer.C05PacketPlayerLook.class, new MoonClass_wv_xj(C03PacketPlayer.C05PacketPlayerLook.class));
        a(C03PacketPlayer.C06PacketPlayerPosLook.class, new MoonClass_wv_xk(C03PacketPlayer.C06PacketPlayerPosLook.class));
        a(C0FPacketConfirmTransaction.class, new MoonClass_wv_xs(C0FPacketConfirmTransaction.class));
        a(C08PacketPlayerBlockPlacement.class, new MoonClass_wv_xm(C08PacketPlayerBlockPlacement.class));
        a(C0BPacketEntityAction.class, new MoonClass_wv_xo(C0BPacketEntityAction.class));
        a(C0CPacketInput.class, new MoonClass_wv_xp(C0CPacketInput.class));
        a(C0DPacketCloseWindow.class, new MoonClass_wv_xq(C0DPacketCloseWindow.class));
        a(C0EPacketClickWindow.class, new MoonClass_wv_xr(C0EPacketClickWindow.class));
        a(C01PacketChatMessage.class, new MoonClass_wv_xf(C01PacketChatMessage.class));
        a(C02PacketUseEntity.class, new MoonClass_wv_xg(C02PacketUseEntity.class));
        a(C07PacketPlayerDigging.class, new MoonClass_wv_xl(C07PacketPlayerDigging.class));
        a(C09PacketHeldItemChange.class, new MoonClass_wv_xn(C09PacketHeldItemChange.class));
        a(C11PacketEnchantItem.class, new MoonClass_wv_xt(C11PacketEnchantItem.class));
        a(C13PacketPlayerAbilities.class, new MoonClass_wv_xu(C13PacketPlayerAbilities.class));
        a(C14PacketTabComplete.class, new MoonClass_wv_xv(C14PacketTabComplete.class));
        a(C18PacketSpectate.class, new MoonClass_wv_xw(C18PacketSpectate.class));
        a(C19PacketResourcePackStatus.class, new MoonClass_wv_xx(C19PacketResourcePackStatus.class));
        a(S02PacketChat.class, new MoonClass_wv_wy(S02PacketChat.class));
        a(S08PacketPlayerPosLook.class, new MoonClass_wv_wz(S08PacketPlayerPosLook.class));
        a(S12PacketEntityVelocity.class, new MoonClass_wv_xa(S12PacketEntityVelocity.class));
        a(S27PacketExplosion.class, new MoonClass_wv_xb(S27PacketExplosion.class));
        a(S00PacketKeepAlive.class, new MoonClass_wv_wx(S00PacketKeepAlive.class));
        a(S32PacketConfirmTransaction.class, new MoonClass_wv_xc(S32PacketConfirmTransaction.class));
        a(S48PacketResourcePackSend.class, new MoonClass_wv_xd(S48PacketResourcePackSend.class));
    }
}
