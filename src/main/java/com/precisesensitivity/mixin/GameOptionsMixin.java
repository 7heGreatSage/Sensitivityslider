package com.precisesensitivity.mixin;

import com.precisesensitivity.SensitivitySliderCallbacks;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Locale;

@Mixin(GameOptions.class)
public abstract class GameOptionsMixin {
    @Shadow
    @Final
    @Mutable
    private SimpleOption<Double> mouseSensitivity;

    @Inject(
        method = "<init>",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/GameOptions;load()V")
    )
    private void preciseSensitivity$replaceMouseSensitivityOption(CallbackInfo ci) {
        this.mouseSensitivity = new SimpleOption<>(
            "options.sensitivity",
            SimpleOption.emptyTooltip(),
            (optionText, value) -> {
                double percent = value * 200.0;
                return Text.translatable(
                    "options.generic_value",
                    optionText,
                    Text.literal(String.format(Locale.ROOT, "%.1f%%", percent))
                );
            },
            SensitivitySliderCallbacks.INSTANCE,
            0.5,
            value -> {}
        );
    }
}
