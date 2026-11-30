package com.moon.client.command;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.impl.EntityPlayerSPEvent;
import com.moon.client.util.MoonClass_ace;
import com.moon.events.subscription.Subscribe;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class MoonClass_co {
    private static final String cl = ".";
    private final Map<String, Command> cm;

    @Subscribe
    public void a(EntityPlayerSPEvent event) {
        String message = event.message();
        if (message.startsWith(".")) {
            event.cP(true);
            String[] parts = message.substring(1).split(" ");
            String commandName = parts[0];
            Command command = this.cm.get(commandName.toLowerCase());
            if (command == null) {
                MoonClass_ace.ci("<red>This command does not exist!");
                return;
            }

            for (MoonClass_bw arg : command.getBZ()) {
                arg.value(null);
            }

            List arguments = command.getBZ();
            List requiredArguments = command.bU();
            if (requiredArguments.size() > parts.length - 1) {
                this.b(command);
                return;
            }

            if (parts.length > 1) {
                String[] argTokens = Arrays.copyOfRange(parts, 1, parts.length);

                for (int i = 0; i < argTokens.length; i++) {
                    String token = argTokens[i];
                    if (arguments.size() - 1 >= i) {
                        MoonClass_bw argument = (MoonClass_bw)arguments.get(i);
                        boolean consumesRest = argument.cf();
                        if (consumesRest) {
                            if (!argument.b(Arrays.copyOfRange(argTokens, i, argTokens.length))) {
                                MoonClass_ace.ci(
                                    "<red>Failed to parse argument at " + i + " found " + token + " expected " + argument.cg().getSimpleName() + "</red>"
                                );
                                this.b(command);
                                return;
                            }
                            break;
                        }

                        if (!argument.Q(token)) {
                            MoonClass_ace.ci(
                                "<red>Failed to parse argument at " + i + " found " + token + " expected " + argument.cg().getSimpleName() + "</red>"
                            );
                            this.b(command);
                            return;
                        }
                    }
                }
            }

            CommandExecutionResult result = command.bS();
            if (!result.isSuccess()) {
                if (result.getArgument() != null) {
                    MoonClass_ace.ci("<red>Failed to parse argument " + result.getArgument().name() + "</red>");
                    this.b(command);
                }

                if (result.getInfo() != null) {
                    MoonClass_ace.ci("<gray>Useful Information: " + result.getInfo());
                }
            }
        }
    }

    private void b(Command command) {
        StringBuilder messageBuilder = new StringBuilder();
        StringBuilder syntaxBuilder = new StringBuilder();
        messageBuilder.append(String.format("<aqua>%s</aqua><gray> Command (<aqua>%s arguments<gray>):\n", command.getBX(), command.getBZ().size()));

        for (MoonClass_bw argument : command.getBZ()) {
            messageBuilder.append(String.format("<aqua>%s <gray>- %s (<red>%s<gray>)\n", argument.name(), argument.description(), argument.cg().getSimpleName()));
            if (argument.ch()) {
                syntaxBuilder.append(argument.R("")).append(" ");
            } else {
                syntaxBuilder.append("(").append(argument.R("")).append(")").append(" ");
            }
        }

        messageBuilder.append(String.format("\n<gray>Example Syntax: <red>.%s %s", command.getBX(), syntaxBuilder));
        MoonClass_ace.ci(messageBuilder.toString());
    }
}
