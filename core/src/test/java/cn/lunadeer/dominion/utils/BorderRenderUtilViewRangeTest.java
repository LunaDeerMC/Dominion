package cn.lunadeer.dominion.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BorderRenderUtilViewRangeTest {

    @Test
    void smallCuboidKeepsDefaultViewRange() {
        // 4x4x4: diagonal ~6.9 + 32 margin = ~39 blocks, still within the default 64 blocks.
        assertEquals(1.0f, BorderRenderUtil.requiredViewRange(4, 4, 4));
    }

    @Test
    void verticalIgnoreYCuboidCoversWholeHeight() {
        // auto-include-vertical selects y1 = -64 and y2 = 319 -> 383 blocks tall.
        float range = BorderRenderUtil.requiredViewRange(20, 383, 20);
        // diagonal ~384 + 32 margin = 416 blocks -> 416 / 64 = 6.5 -> 7
        assertEquals(7.0f, range);
        // A surface player (~134 blocks above the bottom corner) must stay inside the render range.
        assertTrue(134.0 < range * 64.0);
    }

    @Test
    void largeCuboidScalesWithDiagonal() {
        float range = BorderRenderUtil.requiredViewRange(2048, 512, 2048);
        double diagonal = Math.sqrt(2048.0 * 2048 + 512.0 * 512 + 2048.0 * 2048);
        assertTrue(range * 64.0 > diagonal);
    }
}
