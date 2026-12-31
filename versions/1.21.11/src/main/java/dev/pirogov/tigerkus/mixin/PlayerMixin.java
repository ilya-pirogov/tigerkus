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
 * A player on a server is a {@code ServerPlayer}. Its own {@code hurtServer} rejects some damage first, for example to
 * an invulnerable player or against the PvP rules, and hands the rest to {@code Player.hurtServer}, which this hooks.
 * <p>
 * Per version, because of the name and parameters of the game's method that hurts an entity.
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
