package com.starsvisual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class StarsVisualClient implements ClientModInitializer {
    public static KeyBinding toggleHudKey;
    public static boolean hudEnabled = true;
    private static int rainbowTick = 0;

    @Override
    public void onInitializeClient() {
        toggleHudKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.starsvisual.toggle_hud",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleHudKey.wasPressed()) hudEnabled = !hudEnabled;
            rainbowTick++;
        });
    }

    public static int rainbowColor() {
        float hue = (rainbowTick % 360) / 360.0f;
        return java.awt.Color.HSBtoRGB(hue, 0.85f, 1.0f);
    }
}
