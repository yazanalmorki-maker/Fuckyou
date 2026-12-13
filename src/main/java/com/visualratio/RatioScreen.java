package com.visualratio;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.Locale;

public class RatioScreen extends Screen {
    public RatioScreen() {
        super(Text.literal("VisualRatio"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height - 90;

        double start = (VisualRatio.stretch - VisualRatio.MIN) / (VisualRatio.MAX - VisualRatio.MIN);
        addDrawableChild(new SliderWidget(x, y, 200, 20, Text.empty(), start) {
            { updateMessage(); }

            @Override
            protected void updateMessage() {
                setMessage(Text.literal(String.format(Locale.ROOT, "Stretch: %.2f", VisualRatio.stretch)));
            }

            @Override
            protected void applyValue() {
                float raw = (float) (VisualRatio.MIN + value * (VisualRatio.MAX - VisualRatio.MIN));
                VisualRatio.set(Math.round(raw * 100) / 100f);
            }
        });

        preset("Normal", 1.0f, x, y + 25);
        preset("16:10", 1.11f, x + 51, y + 25);
        preset("4:3", 1.33f, x + 102, y + 25);
        preset("5:4", 1.42f, x + 153, y + 25);
    }

    private void preset(String name, float value, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(name), b -> {
            VisualRatio.set(value);
            clearAndInit();
        }).dimensions(x, y, 47, 20).build());
    }

    // No blur or dimming, so the stretch is visible while adjusting.
    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void removed() {
        VisualRatio.save();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
