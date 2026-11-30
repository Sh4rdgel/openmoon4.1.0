package com.moon.client.via;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.render.MoonClass_sg;
import com.moon.client.render.MoonClass_sj;
import com.moon.client.render.MoonClass_vf;
import com.moon.client.render.MoonClass_vk;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClass_qg {
    private static final TaggedLogger Dp = Logger.tag("engine/task");
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_qi Dq = new MoonClass_qi();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_sg Dr;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean wj;

    public void te() {
        if (this.Dr == null) {
            Dp.error("Illegal task setup call (dispatcher == NULL)");
        } else {
            if (this.Dr.uJ().getMode() != 0) {
                this.Dq.DL(this.Dr.uJ().getMode());
            }

            if (this.Dq.tt()) {
                this.Dq.b(this.Dr);
            }
        }
    }

    public void a(MoonClass_sj shape) {
        this.Dq.a(shape);
    }

    public void a(MoonClass_vf modifier) {
        this.Dq.a(modifier);
    }

    public void render() {
        if (this.wj) {
            Dp.error("Cannot render a task twice at once!");
        } else if (this.Dr == null) {
            Dp.error("Cannot render a task (dispatcher == NULL)");
        } else {
            MoonClass_sg dispatcher = MoonClass_vk.e(this.Dr);
            if (dispatcher == null) {
                if (!this.Dq.DK()) {
                    this.Dq.rV();
                }
            } else {
                this.wj = true;
                dispatcher.b(this.Dq);
                this.wj = false;
            }
        }
    }

    public static MoonClass_qh tf() {
        return new MoonClass_qh();
    }
}
