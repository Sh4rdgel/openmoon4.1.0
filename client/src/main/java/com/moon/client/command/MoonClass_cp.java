package com.moon.client.command;

import com.moon.client.event.impl.GuiChatKeyTypedEvent;
import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class MoonClass_cp {
    private static final String cn = ".";
    private Map<String, Command> cd;
    private String co;
    private boolean cp;
    private String cq;

    public MoonClass_cp(Map<String, Command> commands) {
        this.cd = commands;
    }

    @Subscribe
    public void a(GuiChatKeyTypedEvent event) {
        String message = event.message().toLowerCase();
        if (message.startsWith(".")) {
            String[] parts = message.substring(1).split(" ");
            if (this.cq.equals(message)) {
                event.cR(this.co);
                event.cS(this.cp);
                return;
            }

            if (parts.length == 0) {
                this.a(event, message);
                return;
            }

            boolean completingCommand = parts.length == 1 && !message.endsWith(" ");
            String commandToken = parts[0];
            if (completingCommand) {
                Tuple bestMatch = this.cd.values().stream().map(candidateCommand -> {
                    int bestScore = FuzzySearch.ratio(commandToken, candidateCommand.getBX().toLowerCase());

                    for (String alias : candidateCommand.getBY()) {
                        int aliasScore = FuzzySearch.ratio(commandToken, alias.toLowerCase());
                        if (bestScore > aliasScore) {
                            bestScore = aliasScore;
                        }
                    }

                    return new Tuple<>(candidateCommand, bestScore);
                }).max(Comparator.comparing(Tuple::getSecond)).orElse(null);
                if (bestMatch == null || (Integer)bestMatch.getSecond() <= 0) {
                    this.a(event, message);
                    return;
                }

                String suggestion = "." + ((Command)bestMatch.getFirst()).getBX().toLowerCase();
                event.cR(suggestion);
                event.cS(true);
                this.co = suggestion;
                this.cp = true;
            } else {
                Command command = this.cd.get(commandToken);
                if (command == null) {
                    this.a(event, message);
                    return;
                }

                int argIndex = parts.length - (message.endsWith(" ") ? 1 : 2);
                List arguments = command.getBZ();
                if (arguments.size() - 1 < argIndex) {
                    this.a(event, message);
                    return;
                }

                MoonClass_bw argument = (MoonClass_bw)arguments.get(argIndex);
                if (argument.ce() == AlwaysEnum_bz.ALWAYS) {
                    String[] prefixTokens = Arrays.copyOfRange(parts, 0, argIndex + 1);
                    event.cR(this.a(argument, prefixTokens, parts));
                    event.cS(true);
                } else if (message.endsWith(" ")) {
                    event.cR(this.a(argument, parts, parts));
                    event.cS(false);
                } else {
                    this.a(event, message);
                }
            }
        }

        this.cq = message;
    }

    private void a(GuiChatKeyTypedEvent event, String message) {
        event.cR("");
        this.co = "";
        this.cp = false;
        this.cq = message;
    }

    private String a(MoonClass_bw<?> argument, String[] prefixTokens, String[] allTokens) {
        String prefix = String.join(" ", prefixTokens);
        String lastToken = allTokens[allTokens.length - 1];
        String completion = "." + prefix + " " + argument.R(lastToken);
        this.co = completion;
        this.cp = argument.ce() == AlwaysEnum_bz.ALWAYS;
        return completion;
    }
}
