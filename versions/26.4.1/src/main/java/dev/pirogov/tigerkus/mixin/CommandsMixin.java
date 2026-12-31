package dev.pirogov.tigerkus.mixin;

import com.mojang.brigadier.CommandDispatcher;
import dev.pirogov.tigerkus.TigerKusCommands;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the commands of the mod to those of the game.
 * <p>
 * The game registers all its commands in {@code Commands.registerVanillaCommands}, again on every /reload. Right
 * after it, the game converts the dispatcher, the object that holds the commands, and throws it away.
 * <p>
 * Per version, because of where the game registers its commands.
 */
@Mixin(Commands.class)
public abstract class CommandsMixin {
    /** Runs at the end of the method. Static, because the method is. */
    @Inject(method = "registerVanillaCommands", at = @At("RETURN"))
    private static void registerTigerKusCommands(CommandDispatcher<CommandSourceStack> dispatcher,
            Commands.CommandSelection selection, CommandBuildContext buildContext, CallbackInfo ci) {
        TigerKusCommands.register(dispatcher);
    }
}
