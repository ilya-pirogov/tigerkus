package dev.pirogov.tigerkus.mixin;

import dev.pirogov.tigerkus.Settings;
import dev.pirogov.tigerkus.TigerKus;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Makes mobs flee from tigers and never choose one as a target.
 * <p>
 * A mixin is merged into a class of the game when that class is loaded: here into {@link Mob}, the base class of
 * every creature with an AI. The game itself offers no way to observe or change what these two methods do, and the
 * loaders' own events for it differ from loader to loader; a mixin is the same code for all of them.
 */
@Mixin(Mob.class)
public abstract class MobMixin {
    /** The game's own field, declared here to make it accessible: the tasks a mob chooses from, by priority. */
    @Shadow
    @Final
    protected GoalSelector goalSelector;

    /** Runs at the end of the constructor of every mob and gives hostile ones the goal to keep away from tigers. */
    @Inject(method = "<init>", at = @At("RETURN"))
    private void addAvoidTigersGoal(CallbackInfo ci) {
        Mob self = (Mob) (Object) this;
        Settings.Avoiding settings = TigerKus.config.settings.avoiding;
        if (settings.enabled && self.level() instanceof ServerLevel
                && self instanceof PathfinderMob mob && self instanceof Enemy) {
            goalSelector.addGoal(3, new AvoidEntityGoal<>(mob, Player.class,
                    player -> TigerKus.config.isTiger(player.getUUID()),
                    settings.maxDist, settings.walkSpeedModifier, settings.sprintSpeedModifier,
                    EntitySelector.NO_CREATIVE_OR_SPECTATOR::test));
        }
    }

    /** Runs before a mob takes a new target and, when that is a tiger, cancels the call: the old target stays. */
    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void ignoreTigers(LivingEntity target, CallbackInfo ci) {
        if (target instanceof Player && TigerKus.config.isTiger(target.getUUID())) {
            ci.cancel();
        }
    }
}
