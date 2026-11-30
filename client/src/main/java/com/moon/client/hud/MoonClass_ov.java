package com.moon.client.hud;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.util.MoonClass_acv;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.util.Tuple;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

@RequiredArgsConstructor
public class MoonClass_ov {
    @Getter
    private final List<MoonClass_ol> zZ;
    @Getter
    private final HUDModule Aa;
    @Getter
    private MoonClass_nl nP;
    @Getter
    private MoonClass_ol Ab = null;
    @Getter
    private float Ac;
    @Getter
    private float Ad;

    @Subscribe
    public void b(GuiIngameRenderGameOverlayEvent4 event) {
        this.eo();
        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.PRE) {
            boolean chatOpen = Minecraft.getMinecraft().currentScreen instanceof GuiChat;
            if (Mouse.isButtonDown(0) && this.Ab == null && chatOpen) {
                Tuple mousePos = this.iP();
                int mouseX = (Integer)mousePos.getFirst();
                int mouseY = (Integer)mousePos.getSecond();

                for (MoonClass_ol element : this.zZ) {
                    if (this.a(mouseX, mouseY, element.x(), element.y(), element.yG(), element.yH())) {
                        this.Ac = element.x() - mouseX;
                        this.Ad = element.y() - mouseY;
                        this.Ab = element;
                        break;
                    }
                }
            } else if (!Mouse.isButtonDown(0)) {
                this.Ab = null;
                this.Ac = this.Ad = 0.0F;
            }

            if (this.Ab != null) {
                if (chatOpen) {
                    Tuple dragMousePos = this.iP();
                    int dragMouseX = (Integer)dragMousePos.getFirst();
                    int dragMouseY = (Integer)dragMousePos.getSecond();
                    this.Ab.x(dragMouseX + this.Ac);
                    this.Ab.y(dragMouseY + this.Ad);
                }

                this.Aa.sf(true);
                this.nP.getVR().ua(true);
                this.nP.getVS().pJ();
            }
        }
    }

    private void eo() {
        if (this.nP == null) {
            this.nP = MoonClass_ah.aJ().bg();
        }
    }

    private Tuple<Integer, Integer> iP() {
        int mouseX = Mouse.getY();
        int mouseY = Display.getHeight() - Mouse.getButtonCount();
        float scaleFactor = MoonClass_acv.getAaf().getScaleFactor();
        scaleFactor *= this.Aa.sh().value();
        mouseX = (int)(mouseX / scaleFactor);
        mouseY = (int)(mouseY / scaleFactor);
        return new Tuple<>(mouseX, mouseY);
    }

    private boolean a(int mouseX, int mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}
