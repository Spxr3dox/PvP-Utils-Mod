package com.pvpmod.hud;

import com.pvpmod.modules.ShiftTap;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

/**
 * Draws enabled module names in the top-right corner of the screen.
 *
 * Layout (each line rendered from right edge, 10 px apart vertically):
 * ┌────────────────────────────────────────┐
 * │                         ShiftTap [H]  │  ← only when ShiftTap is ON
 * │                                        │
 *
 * Color: bright blue (#5599FF) with shadow for readability on any background.
 */
public class HudOverlay {

    /** Pixel gap from the right edge of the screen. */
    private static final int MARGIN_RIGHT = 6;
    /** Pixel gap from the top edge of the screen. */
    private static final int MARGIN_TOP   = 6;
    /** Vertical spacing between module lines. */
    private static final int LINE_HEIGHT  = 11;

    /** ARGB colour for module labels. */
    private static final int COLOR_ACTIVE = 0xFF5599FF;

    public static void init() {
        HudRenderCallback.EVENT.register(HudOverlay::onHudRender);
    }

    private static void onHudRender(DrawContext drawContext, net.minecraft.client.render.RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        TextRenderer tr        = client.textRenderer;
        int          screenW   = client.getWindow().getScaledWidth();
        int          lineIndex = 0;   // increments for each active module line

        // ── ShiftTap ─────────────────────────────────────────────────────────
        if (ShiftTap.enabled) {
            String label = ShiftTap.getHudLabel();            // "ShiftTap [H]"
            int x = screenW - tr.getWidth(label) - MARGIN_RIGHT;
            int y = MARGIN_TOP + lineIndex * LINE_HEIGHT;
            drawContext.drawText(tr, label, x, y, COLOR_ACTIVE, true);
            lineIndex++;
        }

        // ── Additional always-on modules (optional informational line) ────────
        // Uncomment the block below if you want AutoSprint / WTap shown as well.
        /*
        String autoSprintLabel = "AutoSprint";
        int x2 = screenW - tr.getWidth(autoSprintLabel) - MARGIN_RIGHT;
        int y2 = MARGIN_TOP + lineIndex * LINE_HEIGHT;
        drawContext.drawText(tr, autoSprintLabel, x2, y2, 0xFF44FF44, true);
        lineIndex++;

        String wTapLabel = "WTap";
        int x3 = screenW - tr.getWidth(wTapLabel) - MARGIN_RIGHT;
        int y3 = MARGIN_TOP + lineIndex * LINE_HEIGHT;
        drawContext.drawText(tr, wTapLabel, x3, y3, 0xFF44FF44, true);
        */
    }
}
