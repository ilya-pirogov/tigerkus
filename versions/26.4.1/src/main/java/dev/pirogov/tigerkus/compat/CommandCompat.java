package dev.pirogov.tigerkus.compat;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.GameProfileArgument;
import net.minecraft.server.players.NameAndId;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * Adapts two calls of the game's command API for {@code TigerKusCommands}: the check of a permission level, and the
 * players that a player argument stands for.
 * <p>
 * Per version, because of how the game represents permissions and player profiles in commands.
 */
public class CommandCompat {
    /**
     * The check that lets only senders with permission level 2 use a command: the level of /gamemode and /give.
     * It must be the object that {@code Commands.hasPermission} makes: with any other the server does not start.
     */
    public static Predicate<CommandSourceStack> permissionLevel2() {
        return Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS);
    }

    /** The players that a game-profile argument stands for: the name of each by its UUID. */
    public static Map<UUID, String> getPlayers(CommandContext<CommandSourceStack> context, String argument)
            throws CommandSyntaxException {
        Map<UUID, String> players = new LinkedHashMap<>();
        for (NameAndId player : GameProfileArgument.getGameProfiles(context, argument)) {
            players.put(player.id(), player.name());
        }
        return players;
    }
}
