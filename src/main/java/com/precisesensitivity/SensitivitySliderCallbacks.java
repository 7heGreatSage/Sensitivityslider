package com.precisesensitivity;

import com.mojang.serialization.Codec;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.util.math.MathHelper;

import java.util.Optional;

public final class SensitivitySliderCallbacks implements SimpleOption.SliderCallbacks<Double> {
    public static final SensitivitySliderCallbacks INSTANCE = new SensitivitySliderCallbacks();

    // 0.0005 in [0.0, 1.0] corresponds to 0.1% in [0.0%, 200.0%]
    public static final double STEP = 0.0005;

    private SensitivitySliderCallbacks() {
    }

    public static double snap(double value) {
        double clamped = MathHelper.clamp(value, 0.0, 1.0);
        return Math.round(clamped / STEP) * STEP;
    }

    @Override
    public Optional<Double> validate(Double value) {
        return value >= 0.0 && value <= 1.0 ? Optional.of(value) : Optional.empty();
    }

    @Override
    public double toSliderProgress(Double value) {
        return MathHelper.clamp(value, 0.0, 1.0);
    }

    @Override
    public Double fromSliderProgress(double progress) {
        return snap(progress);
    }

    @Override
    public Codec<Double> codec() {
        return SimpleOption.DoubleSliderCallbacks.INSTANCE.codec();
    }
}
