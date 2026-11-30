package com.moon.client.module.impl.movement;
import lombok.Getter;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_gl;
import com.moon.client.module.MoonClass_gl_jo;
import com.moon.client.module.MoonClass_gl_jp;
import com.moon.client.module.MoonClass_gl_jq;
import com.moon.client.module.MoonClass_gl_jr;
import com.moon.client.module.MoonClass_gl_js;
import com.moon.client.module.MoonClass_gl_jt;
import com.moon.client.module.MoonClass_gl_ju;
import com.moon.client.module.MoonClass_gl_jv;
import com.moon.client.setting.MoonClass_yj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yx;
import com.moon.client.setting.MoonClass_ym;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class FlightModule extends Module {
    @Getter
    private final MoonClass_yk_yx<FlightModule.VanillaType> iK = MoonClass_yk_yx.a("mode", FlightModule.VanillaType.class, this)
        .b("Mode", FlightModule.VanillaType.VANILLA)
        .zd();
    @Getter
    public final MoonClass_yk_yt iL = MoonClass_yk_yt.br("vanilla-vertical-speed")
        .a("Vertical Speed", 1.0F, 0.0F, 5.0F, 0.1F)
        .i(() -> this.iK.value() == FlightModule.VanillaType.VANILLA)
        .yS();
    @Getter
    public final MoonClass_yk_yt iM = MoonClass_yk_yt.br("vanilla-horizontal-speed")
        .a("Horizontal Speed", 1.0F, 0.0F, 5.0F, 0.1F)
        .i(() -> this.iK.value() == FlightModule.VanillaType.VANILLA)
        .yS();
    @Getter
    public final MoonClass_yk_yt iN = MoonClass_yk_yt.br("funcraft-speed")
        .a("Speed", 2.0F, 0.0F, 10.0F, 0.1F)
        .i(() -> this.iK.value() == FlightModule.VanillaType.FUN_CRAFT)
        .yS();
    @Getter
    public final MoonClass_yk_yp iO = MoonClass_yk_yp.bj("verus-delay-transactions")
        .b("Delay transactions", true)
        .e(() -> this.iK.value() == FlightModule.VanillaType.VERUS)
        .yK();
    @Getter
    public final MoonClass_yk_yv iP = MoonClass_yk_yv.bu("verus-delay-ticks")
        .a("Transaction delay", 15, 0, 50, 1)
        .k(() -> this.iK.value() == FlightModule.VanillaType.VERUS && this.iO.value())
        .yY();
    @Getter
    public final MoonClass_yk_yp iQ = MoonClass_yk_yp.bj("verus-wait-for-delay")
        .b("Wait for delay", true)
        .e(() -> this.iK.value() == FlightModule.VanillaType.VERUS && this.iO.value())
        .yK();
    @Getter
    public final MoonClass_yk_yp iR = MoonClass_yk_yp.bj("watchdog-boost")
        .b("Damage boost", true)
        .e(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG)
        .yK();
    @Getter
    public final MoonClass_yk_yp iS = MoonClass_yk_yp.bj("watchdog-wait-for-damage")
        .b("Wait for damage", true)
        .e(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG && this.iR.value())
        .yK();
    @Getter
    public final MoonClass_yk_yt iT = MoonClass_yk_yt.br("watchdog-speed")
        .a("Speed", 3.0F, 0.1F, 3.0F, 0.1F)
        .i(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG && this.iR.value())
        .yS();
    @Getter
    public final MoonClass_yk_yp iU = MoonClass_yk_yp.bj("watchdog-drop-fly")
        .b("Drop Fly", true)
        .e(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG)
        .yK();
    @Getter
    public final MoonClass_yk_yt iV = MoonClass_yk_yt.br("watchdog-drop-fly-speed")
        .a("Drop Fly Speed", 3.0F, 0.1F, 3.0F, 0.1F)
        .i(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG && this.iU.value())
        .yS();
    @Getter
    public final MoonClass_yk_yp iW = MoonClass_yk_yp.bj("watchdog-timer-boost")
        .b("Timer boost", true)
        .e(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG && this.iR.value())
        .yK();
    @Getter
    public final MoonClass_yk_yt iX = MoonClass_yk_yt.br("watchdog-timer-amount")
        .a("Timer amount", 2.0F, 0.1F, 5.0F, 0.1F)
        .i(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG && this.iW.value())
        .yS();
    @Getter
    public final MoonClass_yk_yv iY = MoonClass_yk_yv.bu("watchdog-timer-duration")
        .a("Timer duration", 500, 100, 1500, 50)
        .k(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG && this.iW.value())
        .yY();
    public final MoonClass_yk_yp ja = MoonClass_yk_yp.bj("watchdog-silent-timer")
        .b("Silent timer", true)
        .e(() -> this.iK.value() == FlightModule.VanillaType.OLD_WATCHDOG && this.iW.value())
        .yK();
    @Getter
    public final MoonClass_yk_yp iZ = MoonClass_yk_yp.bj("view-bobbing").b("View bobbing", false).yK();

    @Generated
    public MoonClass_yk_yp hc() {
        return this.ja;
    }

    public FlightModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.POST) {
            if (this.iZ.value()) {
                eb.thePlayer.cameraYaw = 0.081F;
            }

            this.ag(this.iK.value().displayName());
        }
    }

    public enum VanillaType implements MoonClass_yj<FlightModule>, MoonClass_ym {
        VANILLA("Vanilla", new MoonClass_gl_jt()),
        VELOCITY("Velocity", new MoonClass_gl_ju()),
        FUN_CRAFT("FunCraft", new MoonClass_gl_jq()),
        BLOCK_DROP("BlockDrop", new MoonClass_gl_jo()),
        NEGATIVITY("Negativity", new MoonClass_gl_jr()),
        COLLISION("Collision", new MoonClass_gl_jp()),
        VERUS("Verus", new MoonClass_gl_jv()),
        OLD_WATCHDOG("Old Watchdog", new MoonClass_gl_js());

        final String name;
        final MoonClass_gl<FlightModule> mode;

        @Override
        public MoonClass_gl<FlightModule> mode() {
            return this.mode;
        }

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        VanillaType(String label, MoonClass_gl<FlightModule> modeHandler) {
            this.name = label;
            this.mode = modeHandler;
        }
    }
}
