package com.moon.client.module.impl.misc;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.EntityRendererRenderWorldPassEvent;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.niRenderEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.render.MoonClass_vo;
import com.moon.client.script.MoonClass_wv;
import com.moon.client.script.MoonClass_ww;
import com.moon.client.util.MoonClass_ace;
import com.moon.events.subscription.Subscribe;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.Packet;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

public class Module_wu extends Module {
    @Accessors(fluent = true)
    @Getter
    private final Map<String, LuaValue> Oz = new HashMap<>();
    @Accessors(fluent = true)
    @Getter
    private final LuaTable OA;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_vo OB;

    public Module_wu(String name, String displayName, String description, LuaTable scriptTable) {
        super(name, displayName, description, CombatEnum_gk.SCRIPTS);
        this.OA = scriptTable;
    }

    @Override
    public void dW() {
        this.bd("on_enable");
        super.dW();
    }

    @Override
    public void disable() {
        this.bd("on_disable");
        super.disable();
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            this.bd("on_tick");
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() != EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
            LuaTable table = new LuaTable();
            table.set("pre", LuaValue.valueOf(event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE));
            table.set("x", (double)event.x());
            table.set("y", (double)event.y());
            table.set("z", (double)event.z());
            table.set("yaw", event.yaw());
            table.set("pitch", event.pitch());
            table.set("ground", LuaValue.valueOf(event.dt()));
            this.a("on_update", table);
            event.x(table.get("x").todouble());
            event.y(table.get("y").todouble());
            event.z(table.get("z").todouble());
            event.yaw(table.get("yaw").tofloat());
            event.pitch(table.get("pitch").tofloat());
            event.dt(table.get("ground").toboolean());
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        LuaTable table = new LuaTable();
        table.set("x", (double)event.x());
        table.set("y", (double)event.y());
        table.set("z", (double)event.z());
        this.a("on_move", table);
        event.x(table.get("x").todouble());
        event.y(table.get("y").todouble());
        event.z(table.get("z").todouble());
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        Packet packet = event.dD();
        MoonClass_wv adapter = MoonClass_ww.h(packet.getClass());
        EnumConnectionState connectionState = EnumConnectionState.getFromPacket(packet);
        if (connectionState != EnumConnectionState.HANDSHAKING && connectionState != EnumConnectionState.LOGIN) {
            EnumPacketDirection direction = event.dC() ? EnumPacketDirection.SERVERBOUND : EnumPacketDirection.CLIENTBOUND;
            Integer packetId = connectionState.getPacketId(direction, packet);
            if (packetId == null) {
                return;
            }

            LuaTable table = adapter != null ? adapter.j(this.c(packet)) : new LuaTable();
            table.set("packet_id", LuaTable.valueOf(packetId));
            table.set("cancel", LuaValue.valueOf(event.cP()));
            this.a(event.dC() ? "on_packet_send" : "on_packet_receive", table);
            if (adapter != null) {
                adapter.a(table, this.c(packet));
            }

            event.cP(table.get("cancel").toboolean());
        }
    }

    @Subscribe
    public void b(GuiIngameRenderGameOverlayEvent4 event) {
        GlStateManager.enableBlend();
        boolean pre = event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.PRE;
        LuaTable table = new LuaTable();
        table.set("pre", LuaValue.valueOf(pre));
        table.set("partial_ticks", LuaValue.valueOf(eb.timer.renderPartialTicks));
        this.a("on_overlay_render", table);
    }

    @Subscribe
    public void a(EntityRendererRenderWorldPassEvent event) {
        if (event.getDX() == EntityRendererRenderWorldPassEvent.PreType.PRE) {
            GlStateManager.enableBlend();
            LuaTable table = new LuaTable();
            table.set("partial_ticks", LuaValue.valueOf(eb.timer.renderPartialTicks));
            this.a("on_world_render", table);
        }
    }

    @Subscribe
    public void c(niRenderEvent event) {
        GlStateManager.enableBlend();
        boolean blur = !event.isCQ();
        LuaTable table = new LuaTable();
        table.set("blur", LuaValue.valueOf(blur));
        table.set("partial_ticks", LuaValue.valueOf(eb.timer.renderPartialTicks));
        this.a("on_effect_render", table);
    }

    private <T> T c(Object value) {
        try {
            return (T)value;
        } catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private void bd(String callbackName) {
        LuaValue callback = this.Oz.computeIfAbsent(callbackName, this.OA::get);
        if (!callback.isnil()) {
            try {
                callback.invoke();
            } catch (LuaError error) {
                MoonClass_ace.ci("<red>Error while executing script module" + this.ec() + " " + error.getMessage());
            }
        }
    }

    private void a(String callbackName, LuaTable argsTable) {
        try {
            LuaValue callback = this.Oz.computeIfAbsent(callbackName, this.OA::get);
            if (!callback.isnil()) {
                try {
                    callback.invoke(argsTable);
                } catch (LuaError error) {
                    MoonClass_ace.ci("<red>Error while executing script module" + this.ec() + " " + error.getMessage());
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
