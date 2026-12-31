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
 * Makes hostile mobs flee from tigers, and refuses a tiger as the target of a mob. {@link Mob} is the base class of
 * every creature with an AI.
 */
@Mixin(Mob.class)
public abstract class MobMixin {
    /** The game's own field, declared here to make it accessible: the tasks a mob chooses from, by priority. */
    @Shadow
    @Final
    protected GoalSelector goalSelector;

    /**
     * Runs at the end of the constructor of every mob and gives hostile ones the goal to keep away from tigers. The
     * goal keeps the distance and speeds it is created with, so a reload of the config changes them only for new mobs.
     */
    @Inject(method = "<init>", at = @At("RETURN"))
    private void addAvoidTigersGoal(CallbackInfo ci) {
        // In the game this object is a Mob. The compiler sees only a MobMixin and allows the cast only through Object.
        Mob self = (Mob) (Object) this;
        Settings.Avoiding avoiding = TigerKus.config.settings.avoiding;
        if (avoiding.enabled && self.level() instanceof ServerLevel
                && self instanceof PathfinderMob mob && self instanceof Enemy) {
            // The lower the number, the more important the goal. 3 is what creepers have for fleeing from cats.
            // "::test" is for 1.21.1 and older, where the parameter accepts no Predicate<Entity>.
            goalSelector.addGoal(3, new AvoidEntityGoal<>(mob, Player.class,
                    player -> TigerKus.config.isTiger(player.getUUID()),
                    avoiding.maxDist, avoiding.walkSpeedModifier, avoiding.sprintSpeedModifier,
                    EntitySelector.NO_CREATIVE_OR_SPECTATOR::test));
        }
    }

    /**
     * Runs before {@code setTarget} and, when the new target is a tiger, cancels the call: the old target stays.
     * Mobs that choose a target through their "brain", such as piglins, hoglins and breezes, do not call
     * {@code setTarget} and still attack a tiger. Against them only {@link dev.pirogov.tigerkus.Repulsion} protects.
     */
    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void ignoreTigers(LivingEntity target, CallbackInfo ci) {
        if (target instanceof Player && TigerKus.config.isTiger(target.getUUID())) {
            ci.cancel();
        }
    }
}
