package com.pvpmod;

import com.pvpmod.hud.HudOverlay;
import com.pvpmod.modules.AutoSprint;
import com.pvpmod.modules.ESP;
import com.pvpmod.modules.ShiftTap;
import com.pvpmod.modules.WTap;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PvpMod implements ClientModInitializer {

    public static final String MOD_ID = "pvpmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("[PvpMod] Initialising...");

        AutoSprint.init();   // Always ON  — auto-sprint when pressing W
        WTap.init();         // Always ON  — releases W for 2 ticks on attack
        ShiftTap.init();     // Toggle H   — holds Shift for 4 ticks on attack
        ESP.init();          // Always ON  — 3-D box on every visible player
        HudOverlay.init();   // Draws module names in the top-right corner

        LOGGER.info("[PvpMod] Ready!");
    }
}
