package com.axiom.knockbacktuner.client;

import com.axiom.knockbacktuner.KnockbackConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.Locale;

public class KnockbackScreen extends Screen {
    private final Screen parent;
    private ButtonWidget toggleButton;

    public KnockbackScreen(Screen parent) {
        super(Text.literal("Knockback Tuner"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 65;

        toggleButton = ButtonWidget.builder(toggleText(), button -> {
            KnockbackConfig.noKnockback = !KnockbackConfig.noKnockback;
            button.setMessage(toggleText());
            KnockbackTunerClient.sendCurrent();
        }).dimensions(x, y, 200, 20).build();
        addDrawableChild(toggleButton);

        SliderWidget slider = new SliderWidget(x, y + 28, 200, 20,
                sliderText(KnockbackConfig.downAdjust), KnockbackConfig.downAdjust) {
            @Override
            protected void updateMessage() {
                setMessage(sliderText((float) this.value));
            }

            @Override
            protected void applyValue() {
                KnockbackConfig.downAdjust = (float) this.value;
                KnockbackTunerClient.sendCurrent();
            }
        };
        addDrawableChild(slider);

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
                .dimensions(x, y + 70, 200, 20).build());
    }

    private Text toggleText() {
        return Text.literal("No Knockback: " + (KnockbackConfig.noKnockback ? "ON" : "OFF"));
    }

    private Text sliderText(float value) {
        return Text.literal(String.format(Locale.ROOT, "Knockback: %.2f", value));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 25, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }
}
