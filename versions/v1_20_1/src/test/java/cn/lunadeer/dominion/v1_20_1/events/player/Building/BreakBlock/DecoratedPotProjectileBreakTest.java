package cn.lunadeer.dominion.v1_20_1.events.player.Building.BreakBlock;

import cn.lunadeer.dominion.api.dtos.flag.Flags;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class DecoratedPotProjectileBreakTest {

    @Test
    void mapsProjectilesToTheirDedicatedImpactFlag() {
        assertSame(Flags.ARROW_HIT, DecoratedPotProjectileBreak.projectileFlag("ARROW"));
        assertSame(Flags.ARROW_HIT, DecoratedPotProjectileBreak.projectileFlag("SPECTRAL_ARROW"));
        assertSame(Flags.TRIDENT_HIT, DecoratedPotProjectileBreak.projectileFlag("TRIDENT"));
        assertSame(Flags.FIREBALL_HIT, DecoratedPotProjectileBreak.projectileFlag("FIREBALL"));
        assertSame(Flags.FIREBALL_HIT, DecoratedPotProjectileBreak.projectileFlag("SMALL_FIREBALL"));
        assertSame(Flags.FIREBALL_HIT, DecoratedPotProjectileBreak.projectileFlag("DRAGON_FIREBALL"));
        assertSame(Flags.WIND_CHARGE_HIT, DecoratedPotProjectileBreak.projectileFlag("WIND_CHARGE"));
        assertSame(Flags.WIND_CHARGE_HIT, DecoratedPotProjectileBreak.projectileFlag("BREEZE_WIND_CHARGE"));
        assertSame(Flags.EGG, DecoratedPotProjectileBreak.projectileFlag("EGG"));
    }

    @Test
    void fallsBackToBreakBlockWhenProjectileHasNoDedicatedFlag() {
        assertSame(Flags.BREAK_BLOCK, DecoratedPotProjectileBreak.projectileFlag("SNOWBALL"));
        assertSame(Flags.BREAK_BLOCK, DecoratedPotProjectileBreak.projectileFlag("FIREWORK_ROCKET"));
        assertSame(Flags.BREAK_BLOCK, DecoratedPotProjectileBreak.projectileFlag("WITHER_SKULL"));
    }
}
