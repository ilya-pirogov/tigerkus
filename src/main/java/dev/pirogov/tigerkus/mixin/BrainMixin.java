package dev.pirogov.tigerkus.mixin;

import dev.pirogov.tigerkus.TigerKus;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

/**
 * The rule of {@link MobMixin} that no mob chooses a tiger as its target, for the mobs that do not use
 * {@code Mob.setTarget}: piglins, hoglins, zoglins, breezes, creakings and wardens keep their target in their
 * {@link Brain}, as the memory {@code ATTACK_TARGET}.
 * <p>
 * The game writes that memory through three public methods, depending on the mob and on whether it was hurt, so each
 * of them is stopped here; the private method behind them has other parameters in every other version of the game.
 * The old target stays.
 */
@Mixin(Brain.class)
public abstract class BrainMixin {
    @Inject(method = "setMemory(Lnet/minecraft/world/entity/ai/memory/MemoryModuleType;Ljava/lang/Object;)V",
            at = @At("HEAD"), cancellable = true)
    private void ignoreTigers(MemoryModuleType<?> type, Object value, CallbackInfo ci) {
        cancelIfTiger(type, value, ci);
    }

    @Inject(method = "setMemory(Lnet/minecraft/world/entity/ai/memory/MemoryModuleType;Ljava/util/Optional;)V",
            at = @At("HEAD"), cancellable = true)
    private void ignoreTigers(MemoryModuleType<?> type, Optional<?> value, CallbackInfo ci) {
        cancelIfTiger(type, value.orElse(null), ci);
    }

    @Inject(method = "setMemoryWithExpiry", at = @At("HEAD"), cancellable = true)
    private void ignoreTigers(MemoryModuleType<?> type, Object value, long timeToLive, CallbackInfo ci) {
        cancelIfTiger(type, value, ci);
    }

    @Unique
    private static void cancelIfTiger(MemoryModuleType<?> type, Object value, CallbackInfo ci) {
        if (type == MemoryModuleType.ATTACK_TARGET
                && value instanceof Player player && TigerKus.config.isTiger(player.getUUID())) {
            ci.cancel();
        }
    }
}
