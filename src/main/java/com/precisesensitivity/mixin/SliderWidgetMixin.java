package com.precisesensitivity.mixin;

import com.precisesensitivity.SensitivitySliderCallbacks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.option.MouseOptionsScreen;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SliderWidget.class)
public abstract class SliderWidgetMixin {
    @Shadow
    protected double value;

    @Shadow
    protected abstract void setValue(double value);

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void preciseSensitivity$fineStepWithArrows(KeyInput input, CallbackInfoReturnable<Boolean> cir) {
        if (!input.isLeft() && !input.isRight()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (!(client.currentScreen instanceof MouseOptionsScreen)) {
            return;
        }

        // Only apply fine 0.1% stepping to the Mouse Sensitivity slider
        SliderWidget self = (SliderWidget) (Object) this;
        String sensitivityLabel = Text.translatable("options.sensitivity").getString();
        if (!self.getMessage().getString().startsWith(sensitivityLabel)) {
            return;
        }

        double step = input.hasShift() ? SensitivitySliderCallbacks.STEP * 10.0 : SensitivitySliderCallbacks.STEP;
        double delta = input.isRight() ? step : -step;

        this.setValue(SensitivitySliderCallbacks.snap(this.value + delta));
        cir.setReturnValue(true);
    }
}
