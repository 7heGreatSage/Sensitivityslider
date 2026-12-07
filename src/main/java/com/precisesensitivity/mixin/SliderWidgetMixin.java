package com.precisesensitivity.mixin;

import com.precisesensitivity.SensitivityMath;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.option.MouseOptionsScreen;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SliderWidget.class)
public abstract class SliderWidgetMixin {
    @Shadow
    protected double value;

    @Shadow
    protected abstract void setValue(double value);

    @Unique
    private boolean preciseSensitivity$isSensitivitySlider() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || !(client.currentScreen instanceof MouseOptionsScreen)) {
            return false;
        }
        SliderWidget self = (SliderWidget) (Object) this;
        Text message = self.getMessage();
        if (message == null) {
            return false;
        }
        String sensitivityLabel = Text.translatable("options.sensitivity").getString();
        return message.getString().startsWith(sensitivityLabel);
    }

    @ModifyVariable(method = "setValue", at = @At("HEAD"), argsOnly = true)
    private double preciseSensitivity$snapSliderValue(double value) {
        return preciseSensitivity$isSensitivitySlider() ? SensitivityMath.snap(value) : value;
    }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void preciseSensitivity$fineStepWithArrows(KeyInput input, CallbackInfoReturnable<Boolean> cir) {
        if (!input.isLeft() && !input.isRight()) {
            return;
        }
        if (!preciseSensitivity$isSensitivitySlider()) {
            return;
        }

        double step = input.hasShift() ? SensitivityMath.STEP * 10.0 : SensitivityMath.STEP;
        double delta = input.isRight() ? step : -step;

        this.setValue(SensitivityMath.snap(this.value + delta));
        cir.setReturnValue(true);
    }
}
