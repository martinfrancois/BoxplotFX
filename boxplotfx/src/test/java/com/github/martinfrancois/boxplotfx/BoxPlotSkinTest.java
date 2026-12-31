package com.github.martinfrancois.boxplotfx;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BoxPlotSkinTest {
    @Test
    public void zeroOrInvalidSpanHasNoScale() {
        assertEquals(0.0, BoxPlotSkin.widthFactor(0.0, 0.0), 0.0);
        assertEquals(0.0, BoxPlotSkin.widthFactor(320.0, 0.0), 0.0);
        assertEquals(0.0, BoxPlotSkin.widthFactor(320.0, -1.0), 0.0);
        assertEquals(0.0, BoxPlotSkin.widthFactor(320.0, Double.NaN), 0.0);
        assertEquals(0.0, BoxPlotSkin.widthFactor(320.0, Double.POSITIVE_INFINITY), 0.0);
        assertEquals(0.0, BoxPlotSkin.widthFactor(320.0, Double.MIN_VALUE), 0.0);
    }

    @Test
    public void positiveSpanScalesToTheAvailableWidth() {
        assertEquals(40.0, BoxPlotSkin.widthFactor(320.0, 8.0), 0.0);
    }
}
