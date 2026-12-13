package com.visualratio;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class VisualRatio implements ClientModInitializer {
    public static final float MIN = 0.5f;
    public static final float MAX = 2.0f;
    public static float stretch = 1.0f;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("visualratio.txt");

    @Override
    public void onInitializeClient() {
        load();
        KeyBinding open = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Open VisualRatio", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "VisualRatio"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.wasPressed()) {
                client.setScreen(new RatioScreen());
            }
        });
    }

    public static void set(float value) {
        stretch = Math.max(MIN, Math.min(MAX, value));
    }

    private static void load() {
        try {
            if (Files.exists(FILE)) set(Float.parseFloat(Files.readString(FILE).trim()));
        } catch (IOException | NumberFormatException ignored) {
        }
    }

    public static void save() {
        try {
            Files.writeString(FILE, Float.toString(stretch));
        } catch (IOException ignored) {
        }
    }
}
