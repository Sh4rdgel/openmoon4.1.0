package com.moon.client.module.impl.player;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.InventoryPlayerAkqEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.GoldenHeadEnum_mk;
import com.moon.client.module.Module;
import com.moon.client.module.PitItemTypeRecord_mj;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.util.MoonClass_ace;
import com.moon.client.util.MoonClass_acr;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import java.util.HashSet;
import java.util.Locale;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ThePitModule extends Module {
    private final MoonClass_yk_yp oc = MoonClass_yk_yp.bj("automath").b("Auto Math", true).bk("Automatically solves \"QUICK MATHS\" prompts").yK();
    private final MoonClass_yk_yz<GoldenHeadEnum_mk> od = MoonClass_yk_yz.c("auto-use-features", GoldenHeadEnum_mk.class)
        .a(
            "Auto-use features",
            GoldenHeadEnum_mk.GOLDEN_HEAD,
            GoldenHeadEnum_mk.AAA_RATED_STEAK,
            GoldenHeadEnum_mk.FRACTURED_SOUL,
            GoldenHeadEnum_mk.RAGE_POTATO
        )
        .zi();
    @Getter
    private final MoonClass_yk_yp oe = MoonClass_yk_yp.bj("hide-rewound-bots").b("Hide rewound bots", true).yK();
    private static final int of = 36;
    private static final int og = -1;
    private static final String oh = "Solve: ";
    private static final String oi = "QUICK MATHS";
    private static final String oj = "[0-9+\\-*/^().\\s]+";
    private final Queue<String> ok = new ConcurrentLinkedQueue<>();
    private final MoonClass_acy ol = new MoonClass_acy();
    private int om = -1;
    private PitItemTypeRecord_mj on;
    private boolean oo;

    public ThePitModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (!this.ok.isEmpty() && this.oc.value()) {
            String pendingAnswer = this.ok.poll();
            MoonClass_acr.ci(pendingAnswer);
        }

        Packet packet = event.dD();
        if (!event.dC() && packet instanceof S02PacketChat) {
            IChatComponent chatComponent = ((S02PacketChat)packet).getChatComponent();
            if (chatComponent != null) {
                String formattedText = chatComponent.getFormattedText();
                String strippedText = StringUtils.stripControlCodes(formattedText);
                if (strippedText.contains("QUICK MATHS") && strippedText.contains("Solve: ")) {
                    String normalizedText = StringUtils.gn(strippedText);
                    int solveIndex = normalizedText.indexOf("Solve: ");
                    if (solveIndex >= 0) {
                        String expression = normalizedText.substring(solveIndex + "Solve: ".length()).replace("x", "*").replace("X", "*").replace("×", "*").replace("÷", "/").trim();
                        if (!expression.isEmpty() && expression.matches("[0-9+\\-*/^().\\s]+")) {
                            try {
                                double result = new ThePitModule.Inner_a(expression).ja();
                                if (Double.isNaN(result) || Double.isInfinite(result)) {
                                    throw new ArithmeticException("result was not finite");
                                }

                                String formattedResult = q(result);
                                this.ok.clear();
                                if (this.oc.value()) {
                                    this.ok.add("/achat " + formattedResult);
                                }
                            } catch (Exception exception) {
                                String errorMessage = exception.getMessage() != null ? exception.getMessage() : exception.getClass().getSimpleName();
                                MoonClass_ah.aJ()
                                    .bc()
                                    .a(
                                        Notification.builder()
                                            .title("The Pit - Auto Math")
                                            .message("Failed to solve expression. " + errorMessage)
                                            .type(SuccessEnum_pc.ERROR)
                                            .duration(3000L)
                                            .build()
                                    );
                            }
                        } else {
                            MoonClass_ah.aJ()
                                .bc()
                                .a(
                                    Notification.builder()
                                        .title("The Pit - Auto Math")
                                        .message("Could not calculate expression. Possibly unsafe.")
                                        .type(SuccessEnum_pc.ERROR)
                                        .duration(3000L)
                                        .build()
                                );
                        }
                    }
                }
            }
        }
    }

    @Override
    public void disable() {
        if (eb.thePlayer != null && this.om != -1) {
            eb.thePlayer.inventory.currentItem = this.om;
        }

        this.iV();
        super.disable();
    }

    private void iV() {
        if (this.oo) {
            this.w(this.iW());
        }

        this.om = -1;
        this.on = null;
        this.oo = false;
    }

    @Subscribe
    public void a(InventoryPlayerAkqEvent event) {
        if (this.om != -1) {
            event.currentItem(this.om);
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            if (eb.thePlayer == null || eb.theWorld == null) {
                this.iV();
            } else if (this.on != null) {
                this.b(this.on);
            } else {
                if (this.oo) {
                    if (eb.thePlayer.isUsingItem()) {
                        this.w(true);
                        return;
                    }

                    this.oo = false;
                    this.w(this.iW());
                }

                if (this.om != -1) {
                    eb.thePlayer.inventory.currentItem = this.om;
                    this.om = -1;
                    this.ol.si();
                } else if (eb.currentScreen == null) {
                    if (this.ol.v(300L)) {
                        for (PitItemTypeRecord_mj itemEntry : this.iX()) {
                            GoldenHeadEnum_mk itemType = itemEntry.pitItemType();
                            if (this.od.b(itemType)) {
                                this.a(itemEntry);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    private void a(PitItemTypeRecord_mj itemEntry) {
        int hotbarSlot = itemEntry.slot().slotNumber - 36;
        this.om = eb.thePlayer.inventory.currentItem;
        eb.thePlayer.inventory.currentItem = hotbarSlot;
        if (eb.thePlayer.isUsingItem()) {
            this.on = itemEntry;
        } else {
            this.b(itemEntry);
        }
    }

    private void b(PitItemTypeRecord_mj itemEntry) {
        this.on = null;
        ItemStack heldStack = eb.thePlayer.inventory.getCurrentItem();
        GoldenHeadEnum_mk itemType = itemEntry.pitItemType();
        if (heldStack != null && Item.getIdFromItem(heldStack.getItem()) == itemType.itemId()) {
            eb.playerController.sendUseItem(eb.thePlayer, eb.theWorld, heldStack);
            eb.rightClickDelayTimer = 4;
            EnumAction useAction = heldStack.getItemUseAction();
            if (eb.thePlayer.isUsingItem() && (useAction == EnumAction.EAT || useAction == EnumAction.DRINK)) {
                this.oo = true;
                this.w(true);
            }

            MoonClass_ace.ci("<red>" + itemType.displayName() + " <gray>was successfully used!");
        }
    }

    private void w(boolean pressed) {
        KeyBinding.setKeyBindState(eb.gameSettings.keyBindUseItem.getKeyCode(), pressed);
    }

    private boolean iW() {
        int keyCode = eb.gameSettings.keyBindUseItem.getKeyCode();
        return keyCode < 0 ? Mouse.isButtonDown(keyCode + 100) : Keyboard.isKeyDown(keyCode);
    }

    private Set<PitItemTypeRecord_mj> iX() {
        HashSet matchingItems = new HashSet();
        if (eb.thePlayer != null && eb.thePlayer.inventoryContainer != null) {
            GoldenHeadEnum_mk[] itemTypes = GoldenHeadEnum_mk.values();

            for (Slot slot : eb.thePlayer.inventoryContainer.inventorySlots) {
                if (slot.slotNumber >= 36) {
                    ItemStack stack = slot.getStack();
                    if (stack != null) {
                        for (GoldenHeadEnum_mk itemType : itemTypes) {
                            boolean matchesPredicate = itemType.predicate().test(eb, stack);
                            boolean matchesItemId = itemType.itemId() == Item.getIdFromItem(stack.getItem());
                            if (matchesPredicate && matchesItemId) {
                                matchingItems.add(new PitItemTypeRecord_mj(itemType, slot, stack));
                            }
                        }
                    }
                }
            }

            return matchingItems;
        } else {
            return matchingItems;
        }
    }

    private static String q(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1.0E15) {
            return String.valueOf((long)value);
        }

        String formatted = String.format(Locale.ROOT, "%.2f", value);
        return formatted.replaceAll("0+$", "").replaceAll("\\.$", "");
    }

    private static final class Inner_a {
        private final String op;
        private int oq = -1;
        private int or;

        Inner_a(String expression) {
            this.op = expression;
            this.iZ();
        }

        private void iZ() {
            this.or = ++this.oq < this.op.length() ? this.op.charAt(this.oq) : -1;
        }

        private boolean u(int expectedChar) {
            while (this.or == 32 || this.or == 9) {
                this.iZ();
            }

            if (this.or == expectedChar) {
                this.iZ();
                return true;
            } else {
                return false;
            }
        }

        double ja() {
            double result = this.jb();

            while (this.or == 32 || this.or == 9) {
                this.iZ();
            }

            if (this.oq < this.op.length()) {
                throw new IllegalArgumentException("Unexpected '" + (char)this.or + "'");
            } else {
                return result;
            }
        }

        private double jb() {
            double value = this.jc();

            while (true) {
                while (!this.u(43)) {
                    if (!this.u(45)) {
                        return value;
                    }

                    value -= this.jc();
                }

                value += this.jc();
            }
        }

        private double jc() {
            double value = this.jd();

            while (true) {
                while (!this.u(42)) {
                    if (!this.u(47)) {
                        return value;
                    }

                    double divisor = this.jd();
                    if (divisor == 0.0) {
                        throw new ArithmeticException("Division by zero");
                    }

                    value /= divisor;
                }

                value *= this.jd();
            }
        }

        private double jd() {
            double base = this.je();
            return this.u(94) ? Math.pow(base, this.jd()) : base;
        }

        private double je() {
            if (this.u(43)) {
                return this.je();
            } else {
                return this.u(45) ? -this.je() : this.jf();
            }
        }

        private double jf() {
            if (this.u(40)) {
                double innerValue = this.jb();
                if (!this.u(41)) {
                    throw new IllegalArgumentException("Missing ')'");
                } else {
                    return innerValue;
                }
            } else {
                while (this.or == 32 || this.or == 9) {
                    this.iZ();
                }

                int startPos = this.oq;

                while (this.or >= 48 && this.or <= 57 || this.or == 46) {
                    this.iZ();
                }

                if (startPos == this.oq) {
                    throw new IllegalArgumentException(this.or == -1 ? "Unexpected end" : "Unexpected '" + (char)this.or + "'");
                } else {
                    return Double.parseDouble(this.op.substring(startPos, this.oq));
                }
            }
        }
    }
}
