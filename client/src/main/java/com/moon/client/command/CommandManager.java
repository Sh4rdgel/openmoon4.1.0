package com.moon.client.command;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.Map;

public class CommandManager {
    @Accessors(fluent = true)
    @Getter
    private final Map<String, Command> cd = new HashMap<>();

    public void a(Command command) {
        this.cd.put(command.getBX().toLowerCase(), command);
    }
}
