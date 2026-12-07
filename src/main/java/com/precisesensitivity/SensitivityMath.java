package com.precisesensitivity;

import net.minecraft.util.math.MathHelper;

public final class SensitivityMath {
    // 0.0005 in [0.0, 1.0] corresponds to 0.1% in [0.0%, 200.0%]
    public static final double STEP = 0.0005;

    private SensitivityMath() {
    }

    public static double snap(double value) {
        double clamped = MathHelper.clamp(value, 0.0, 1.0);
        return Math.round(clamped / STEP) * STEP;
    }
}
