package com.moon.client.command.impl;

import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_cj;

public class DistanceCommand2 extends Command {
    private final MoonClass_bw_cj cI = MoonClass_bw_cj.cp().b(-10.0F, 10.0F).U("distance").V("The distance you want to clip").cj().ck();

    public DistanceCommand2(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        bV.thePlayer.setPositionAndUpdate(bV.thePlayer.posX, bV.thePlayer.posY + this.cI.value().floatValue(), bV.thePlayer.posZ);
        return CommandExecutionResult.builder().success(true).build();
    }
}
