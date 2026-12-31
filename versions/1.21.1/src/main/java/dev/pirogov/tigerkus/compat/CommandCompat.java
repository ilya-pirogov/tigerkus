package dev.pirogov.tigerkus.compat;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.GameProfileArgument;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * The two calls of the command API that differ between versions of the game.
 * <p>
 * This version still has the calls of 1.20.1: a permission is a level from 0 to 4, and a player argument yields
 * {@link GameProfile}s. In 1.21.11 a permission is an object, and a player argument yields {@code NameAndId}s.
 */
public class CommandCompat {
    /** The check that lets only senders with permission level 2 use a command: the level of /gamemode and /give. */
    public static Predicate<CommandSourceStack> permissionLevel2() {
        return source -> source.hasPermission(2);
    }

    /** The players that a game-profile argument stands for: the name of each by its UUID. */
    public static Map<UUID, String> getPlayers(CommandContext<CommandSourceStack> context, String argument)
            throws CommandSyntaxException {
        Map<UUID, String> players = new LinkedHashMap<>();
        for (GameProfile profile : GameProfileArgument.getGameProfiles(context, argument)) {
            players.put(profile.getId(), profile.getName());
        }
        return players;
    }
}
