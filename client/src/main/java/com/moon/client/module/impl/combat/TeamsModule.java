package com.moon.client.module.impl.combat;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;

public class TeamsModule extends Module {
    private final MoonClass_yk_yp fJ = MoonClass_yk_yp.bj("name").b("Name", true).yK();
    private final MoonClass_yk_yp fK = MoonClass_yk_yp.bj("team").b("Scoreboard team", true).yK();
    private final MoonClass_yk_yp fL = MoonClass_yk_yp.bj("wool").b("Check for wool", true).yK();

    public TeamsModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    public boolean d(EntityPlayer player) {
        EnumChatFormatting selfColor = this.e(eb.thePlayer);
        EnumChatFormatting targetColor = this.e(player);
        if (selfColor != null && selfColor == targetColor && this.fJ.value()) {
            return true;
        } else if (eb.thePlayer.getTeam() != null && this.fK.value() && player.isOnSameTeam(eb.thePlayer)) {
            return true;
        } else {
            ItemStack helmetStack = eb.thePlayer.inventory.armorInventory[3];
            if (helmetStack != null && this.fL.value()) {
                Item helmetItem = helmetStack.getItem();
                return helmetItem instanceof ItemBlock && ItemStack.areItemsEqual(helmetStack, player.inventory.armorInventory[3]);
            } else {
                return false;
            }
        }
    }

    private EnumChatFormatting e(EntityPlayer player) {
        if (player.getDisplayName() == null) {
            return null;
        }

        for (EnumChatFormatting formatting : EnumChatFormatting.values()) {
            if (formatting != EnumChatFormatting.RESET && player.getDisplayName().getFormattedText().substring(0, 2).contains(formatting.toString())) {
                return formatting;
            }
        }

        return null;
    }
}
