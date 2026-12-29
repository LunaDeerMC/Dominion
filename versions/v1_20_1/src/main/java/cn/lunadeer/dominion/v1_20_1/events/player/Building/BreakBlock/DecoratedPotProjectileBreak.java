package cn.lunadeer.dominion.v1_20_1.events.player.Building.BreakBlock;

import cn.lunadeer.dominion.api.dtos.flag.Flags;
import cn.lunadeer.dominion.api.dtos.flag.PriFlag;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityChangeBlockEvent;

import static cn.lunadeer.dominion.misc.Others.checkPrivilegeFlag;

/**
 * Protects decorated pots from being destroyed by player-fired projectiles.
 * <p>
 * Paper turns the block removal in {@code DecoratedPotBlock#onProjectileHit} into an
 * {@link EntityChangeBlockEvent} (entity = projectile, block = decorated pot). The regular
 * {@code ProjectileHitEvent} guards only cover some projectile types (and only player shooters),
 * so projectiles without a dedicated listener (snowballs, spectral arrows, firework rockets, ...)
 * could still shatter protected decorated pots. This listener checks the impact permission at the
 * block location before Paper removes the pot.
 */
public class DecoratedPotProjectileBreak implements Listener {

    private static final String DECORATED_POT = "DECORATED_POT";

    @EventHandler(priority = EventPriority.LOWEST)
    public void handler(EntityChangeBlockEvent event) {
        if (event.isCancelled()) return;
        if (!DECORATED_POT.equals(event.getBlock().getType().name())) return;
        // Breaking a decorated pot replaces it with air or water (waterlogged pots).
        if (DECORATED_POT.equals(event.getTo().name())) return;
        Entity entity = event.getEntity();
        if (!(entity instanceof Projectile projectile)) return;
        if (!(projectile.getShooter() instanceof Player player)) return;
        checkPrivilegeFlag(event.getBlock().getLocation(), projectileFlag(projectile.getType().name()), player, event);
    }

    static PriFlag projectileFlag(String typeName) {
        return switch (typeName) {
            case "ARROW", "SPECTRAL_ARROW" -> Flags.ARROW_HIT;
            case "TRIDENT" -> Flags.TRIDENT_HIT;
            case "FIREBALL", "SMALL_FIREBALL", "DRAGON_FIREBALL" -> Flags.FIREBALL_HIT;
            case "WIND_CHARGE", "BREEZE_WIND_CHARGE" -> Flags.WIND_CHARGE_HIT;
            case "EGG" -> Flags.EGG;
            // Snowballs, firework rockets and other impact projectiles have no dedicated
            // privilege flag; fall back to the general block-breaking permission.
            default -> Flags.BREAK_BLOCK;
        };
    }
}
