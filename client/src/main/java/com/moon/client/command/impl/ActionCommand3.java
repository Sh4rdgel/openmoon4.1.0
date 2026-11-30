package com.moon.client.command.impl;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.AnnotationImpl_by;
import com.moon.client.command.Command;
import com.moon.client.command.CommandExecutionResult;
import com.moon.client.command.MoonClass_bw_ci;
import com.moon.client.module.impl.visual.RenderProfilerModule;
import com.moon.client.profiler.MoonClass_po;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.util.MoonClass_ace;
import java.io.IOException;
import java.nio.file.Path;

public class ActionCommand3 extends Command {
    private static final String cB = "profiler";
    private final MoonClass_bw_ci<ActionCommand3.DumpType> cC = MoonClass_bw_ci.d(ActionCommand3.DumpType.class)
        .U("action")
        .V("Dump writes the current render profile to a file, reset clears the collected history.")
        .cj()
        .ck();

    public ActionCommand3(String name, String description, String[] aliases) {
        super(name, description, aliases);
    }

    @Override
    public CommandExecutionResult bS() {
        if (!MoonClass_pr.pG()) {
            MoonClass_ace.ci("<red>Enable the Render Profiler module first.");
            return CommandExecutionResult.builder().success(false).build();
        }

        return switch ((ActionCommand3.DumpType)this.cC.value()) {
            case DUMP -> this.cu();
            case RESET -> this.cv();
        };
    }

    private CommandExecutionResult cu() {
        RenderProfilerModule profilerModule = MoonClass_ah.aJ().ak().f(RenderProfilerModule.class);
        Path outputDir = MoonClass_ah.aJ().aU().toPath().resolve("profiler");

        try {
            Path savedFile = MoonClass_po.a(MoonClass_pr.H(profilerModule.getUt().value()), outputDir);
            MoonClass_ace.ci("<aqua>Render profile saved to <gray>" + savedFile.toAbsolutePath());
            return CommandExecutionResult.builder().success(true).build();
        } catch (IOException exception) {
            MoonClass_ace.ci("<red>Could not save the render profile: " + exception.getMessage());
            return CommandExecutionResult.builder().success(false).build();
        }
    }

    private CommandExecutionResult cv() {
        MoonClass_pr.si();
        MoonClass_ace.ci("<aqua>Render profiler history cleared.");
        return CommandExecutionResult.builder().success(true).build();
    }

    @AnnotationImpl_by(cl = {"dump", "reset"})
    public enum DumpType {
        DUMP,
        RESET;
    }
}
