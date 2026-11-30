package com.moon.client.command;
import lombok.Builder;
import lombok.Getter;

@Builder
public class CommandExecutionResult {
    @Getter
    private boolean success;
    @Getter
    private MoonClass_bw<?> argument;
    @Getter
    private String info;
}
