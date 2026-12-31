package dev.pirogov.tigerkus.mixin;

import dev.pirogov.tigerkus.Repulsion;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Lets a tiger repel an attacker instead of being hurt.
 * <p>
 * All damage to a player goes through {@code Player.hurt}. The game cannot be told to skip it, and the loaders'
 * events for it differ from loader to loader.
 * <p>
 * Per version, because by 1.21.11 the game has replaced {@code hurt} with {@code hurtServer}, which also takes the
 * level.
 */
@Mixin(Player.class)
public abstract class PlayerMixin {
    /** Runs before the player is hurt. Returning false from {@code hurt} means that no damage was done. */
    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void repelAttacker(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (Repulsion.repel((Player) (Object) this, source)) {
            cir.setReturnValue(false);
        }
    }
}
