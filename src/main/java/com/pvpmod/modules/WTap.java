package com.pvpmod.modules;

/**
 * WTap — on every attack the module releases the W key for exactly
 * 2 game ticks so the player's sprint is broken momentarily.
 *
 * A broken sprint creates a small velocity delta that lets critical
 * hits land even without a jump ("ground crit" / wtap crit).
 *
 * Always active, no toggle needed.
 *
 * Actual key suppression is performed inside {@link com.pvpmod.mixin.KeyboardInputMixin}.
 * {@link com.pvpmod.mixin.InteractionManagerMixin} calls {@code onAttack()} on every hit.
 */
public class WTap {

    /** Ticks remaining during which movementForward is suppressed to 0. */
    private static int ticksLeft = 0;

    public static void init() {
        // No events needed here — the mixin handles tick + attack hooks.
    }

    /** Called by {@link com.pvpmod.mixin.InteractionManagerMixin} on every hit. */
    public static void onAttack() {
        ticksLeft = 2;
    }

    /**
     * Called each tick by {@link com.pvpmod.mixin.KeyboardInputMixin}.
     * Returns {@code true} while W must be held at 0.
     */
    public static boolean tick() {
        if (ticksLeft > 0) {
            ticksLeft--;
            return true;   // suppress forward movement this tick
        }
        return false;
    }
}
