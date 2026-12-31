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
 * The two calls of the command API that differ between versions of the game.
 * <p>
 * In this version a permission is an object from {@link CommandPermissionLevels} (up to 26.1 from {@link Commands}),
 * and a player argument yields {@link NameAndId}s. In 1.21.1 and before, a permission is a number, and a player
 * argument yields {@code GameProfile}s.
 */
public class CommandCompat {
    /**
     * The check that lets only senders with permission level 2 use a command: the level of /gamemode and /give.
     * It must be the object that {@code Commands.hasPermission} makes: since 26.4 the game refuses any other.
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
