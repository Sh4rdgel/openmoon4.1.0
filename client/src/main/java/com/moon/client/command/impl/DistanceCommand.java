package com.moon.client.command.impl;

import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_cj;
import com.moon.client.util.MoonClass_acn;

public class DistanceCommand extends Command {
    private final MoonClass_bw_cj cA = MoonClass_bw_cj.cp().b(0.0F, 10.0F).U("distance").V("The distance you want to clip").cj().ck();

    public DistanceCommand(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        float yawRadians = MoonClass_acn.Ed();
        float distance = this.cA.value();
        bV.thePlayer.setPositionAndUpdate(bV.thePlayer.posX + -Math.sin(yawRadians) * distance, bV.thePlayer.posY, bV.thePlayer.posZ + Math.cos(yawRadians) * distance);
        return CommandExecutionResult.builder().success(true).build();
    }
}
