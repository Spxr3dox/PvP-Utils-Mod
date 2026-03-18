package com.pvpmod.modules;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

/**
 * AutoSprint — re-enables sprinting every client tick while the player
 * is pressing W (movementForward > 0) and is not sneaking.
 *
 * Always active, no toggle needed.
 */
public class AutoSprint {

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            if (client.currentScreen != null) return; // pause menu / chat open

            // Only sprint when the player is actually pushing forward
            if (client.player.input.movementForward > 0f
                    && !client.player.isSneaking()) {
                client.player.setSprinting(true);
            }
        });
    }
}
