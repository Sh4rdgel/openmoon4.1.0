package com.moon.client.account;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.MoonClient;
import com.moon.client.command.CommandManager;
import com.moon.client.command.EventBus_dg;
import com.moon.client.command.MoonClass_bo;
import com.moon.client.command.MoonClass_dc;
import com.moon.client.discord.MoonClass_adm;
import com.moon.client.event.Event;
import com.moon.client.friend.MoonClass_gh;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.hud.MoonClass_nu;
import com.moon.client.hud.MoonClass_ol;
import com.moon.client.hud.MoonClass_pb;
import com.moon.client.module.ModuleManager;
import com.moon.client.module.MoonClass_go;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.profiler.MoonClass_pt;
import com.moon.client.render.MoonClass_bImpl_vn;
import com.moon.client.render.MoonClass_uf;
import com.moon.client.render.MoonClass_up;
import com.moon.client.render.MoonClass_vq;
import com.moon.client.setting.MoonClass_zb;
import com.moon.client.target.MoonClass_zl;
import com.moon.client.util.MoonClass_acq;
import com.moon.client.util.MoonClass_acv;
import com.moon.events.EventBus;
import java.io.File;
import java.util.concurrent.ExecutorService;
import lombok.Generated;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClass_ah {
    private static MoonClass_ah aH;
    @Accessors(fluent = true)
    @Getter
    private static long startTime;
    private final TaggedLogger aI = Logger.tag("Moon Client");
    @Accessors(fluent = true)
    @Setter
    private EventBus<Event> aJ;
    @Accessors(fluent = true)
    @Setter
    private ModuleManager aK;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_go aL;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private CommandManager aM;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_bo aN;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_uf aO;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_up aP;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_pt aQ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_dc aR;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_gh aS;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_zl aT;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private File aU;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private ExecutorService aV;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_acq aW;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_al aX;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_am aY;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_vq aZ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_adm ba;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private GuiScreen_aw bb;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_pb bc;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String username;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_aj bd;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_nu be;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_zb bf;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_nl bg;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_bImpl_vn bh;

    public MoonClass_ah() {
        aH = this;
        startTime = System.currentTimeMillis();
    }

    public void ag() {
        this.aI.info("Starting up Moon client");
        this.aO = new MoonClass_uf();
        this.aP = new MoonClass_up();
        this.aJ = new EventBus_dg<>();
        this.aJ.subscribe(new MoonClass_acv());
        new MoonClient().ae();
    }

    public void ah() {
        this.aY.a(this.aX.getAccounts());
        this.aL.a(this.aK.ee().eh().values());
        this.aS.g(this.aU);
        this.aT.g(this.aU);
        this.aZ.yi();
        this.bf.zk();
        File hudDir = new File(this.aU(), "hud");
        if (!hudDir.exists()) {
            hudDir.mkdirs();
        }

        HUDModule hudModule = this.aK.f(HUDModule.class);

        for (MoonClass_ol hudElement : hudModule.tz) {
            hudElement.g(hudDir);
        }
    }

    @Generated
    public TaggedLogger ai() {
        return this.aI;
    }

    @Generated
    public EventBus<Event> aj() {
        return this.aJ;
    }

    @Generated
    public ModuleManager ak() {
        return this.aK;
    }

    @Generated
    public static MoonClass_ah aJ() {
        return aH;
    }
}
