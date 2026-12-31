package dev.pirogov.tigerkus;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/** Protects tigers from damage: the attacker is thrown back instead. */
public class Repulsion {
    /**
     * Called when a player is about to be hurt. If the player is a tiger and the damage comes from a living entity,
     * pushes that entity away.
     *
     * @return whether the attacker was pushed away, in which case the caller cancels the damage
     */
    public static boolean repel(Player player, DamageSource source) {
        Settings.Repulsion repulsion = TigerKus.config.settings.repulsion;
        if (repulsion.enabled && source.getEntity() instanceof LivingEntity attacker
                && TigerKus.config.isTiger(player.getUUID())) {
            Vec3 away = attacker.position().subtract(player.position()).multiply(1, 0, 1).normalize();
            Vec3 push = away.add(0, 0.5, 0).scale(repulsion.strength);
            attacker.setDeltaMovement(attacker.getDeltaMovement().add(push));
            return true;
        }
        return false;
    }
}
