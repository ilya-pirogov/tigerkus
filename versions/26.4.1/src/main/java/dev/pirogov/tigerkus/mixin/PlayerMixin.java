package dev.pirogov.tigerkus.mixin;

import dev.pirogov.tigerkus.Repulsion;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Lets a tiger repel an attacker instead of being hurt.
 * <p>
 * All damage to a player goes through {@code Player.hurtServer}. The game cannot be told to skip it, and the
 * loaders' events for it differ from loader to loader.
 * <p>
 * Per version, because in 1.21.1 and before the method is {@code hurt}, without the level.
 */
@Mixin(Player.class)
public abstract class PlayerMixin {
    /** Runs before the player is hurt. Returning false from {@code hurtServer} means that no damage was done. */
    @Inject(method = "hurtServer", at = @At("HEAD"), cancellable = true)
    private void repelAttacker(ServerLevel level, DamageSource source, float amount,
            CallbackInfoReturnable<Boolean> cir) {
        if (Repulsion.repel((Player) (Object) this, source)) {
            cir.setReturnValue(false);
        }
    }
}
