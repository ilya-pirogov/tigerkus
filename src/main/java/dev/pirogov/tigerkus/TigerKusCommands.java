package dev.pirogov.tigerkus;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.pirogov.tigerkus.compat.CommandCompat;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.GameProfileArgument;
import net.minecraft.network.chat.Component;

import java.util.Map;
import java.util.UUID;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

/**
 * The commands {@code /tigerkus add <player>}, {@code /tigerkus remove <player>} and {@code /tigerkus reload}.
 * The number each one returns is the result of the command, which command blocks and {@code /execute store} can read.
 */
public class TigerKusCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(literal("tigerkus")
                .requires(CommandCompat.permissionLevel2())
                .then(literal("add")
                        .then(argument("player", GameProfileArgument.gameProfile()).executes(TigerKusCommands::add)))
                .then(literal("remove")
                        .then(argument("player", GameProfileArgument.gameProfile()).executes(TigerKusCommands::remove)))
                .then(literal("reload").executes(TigerKusCommands::reload)));
    }

    private static int add(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Map<UUID, String> players = CommandCompat.getPlayers(context, "player");
        players.forEach((uuid, name) -> {
            TigerKus.config.addTiger(uuid);
            reply(context, "Tiger " + name + " has been added to the list!");
        });
        return players.size();
    }

    private static int remove(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Map<UUID, String> players = CommandCompat.getPlayers(context, "player");
        players.forEach((uuid, name) -> {
            TigerKus.config.removeTiger(uuid);
            reply(context, name + " is not Tiger anymore :(");
        });
        return players.size();
    }

    private static int reload(CommandContext<CommandSourceStack> context) {
        if (!TigerKus.config.load()) {
            context.getSource().sendFailure(Component.literal("Config could not be reloaded, see the server log"));
            return 0;
        }
        reply(context, "Config has been reloaded");
        return 1;
    }

    private static void reply(CommandContext<CommandSourceStack> context, String text) {
        boolean tellOtherOperators = false;
        context.getSource().sendSuccess(() -> Component.literal(text), tellOtherOperators);
    }
}
