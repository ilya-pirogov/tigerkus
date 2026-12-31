package dev.pirogov.tigerkus.mixin;

import com.mojang.brigadier.CommandDispatcher;
import dev.pirogov.tigerkus.TigerKusCommands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the commands of the mod to those of the game.
 * <p>
 * The game registers all its commands in the constructor of {@link Commands}, and creates that object anew on every
 * /reload.
 * <p>
 * Per version, because of where the game registers its commands.
 */
@Mixin(Commands.class)
public abstract class CommandsMixin {
    /** The game's own field, declared here to make it accessible. */
    @Shadow
    @Final
    private CommandDispatcher<CommandSourceStack> dispatcher;

    /** Runs at the end of the constructor. */
    @Inject(method = "<init>", at = @At("RETURN"))
    private void registerTigerKusCommands(CallbackInfo ci) {
        TigerKusCommands.register(dispatcher);
    }
}
