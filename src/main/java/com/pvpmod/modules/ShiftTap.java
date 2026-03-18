package com.pvpmod.modules;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

/**
 * ShiftTap — forces the player into sneaking for 4 ticks after every attack.
 * Sneaking while being hit reduces horizontal knockback.
 *
 * Toggle key : H (re-bindable in Controls → PvP Mod)
 * HUD label  : "ShiftTap [H]" shown top-right when enabled.
 */
public class ShiftTap {

    public static boolean enabled = false;
    private static int ticksLeft  = 0;
    private static KeyBinding toggleKey;

    public static void init() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.pvpmod.shifttap",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.pvpmod"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Handle toggle
            while (toggleKey.wasPressed()) {
                enabled = !enabled;
            }

            // Force sneak on the player directly — no mixin needed
            if (ticksLeft > 0 && client.player != null) {
                ticksLeft--;
                // setSneaking controls the server-side sneak state (reduces knockback)
                client.player.setSneaking(true);
            }
        });
    }

    /** Called by InteractionManagerMixin on every hit. */
    public static void onAttack() {
        if (enabled) ticksLeft = 4;
    }

    /** Human-readable label for the HUD, e.g. "ShiftTap [H]". */
    public static String getHudLabel() {
        if (toggleKey == null) return "ShiftTap [H]";
        return "ShiftTap [" + toggleKey.getBoundKeyLocalizedText().getString() + "]";
    }
}
