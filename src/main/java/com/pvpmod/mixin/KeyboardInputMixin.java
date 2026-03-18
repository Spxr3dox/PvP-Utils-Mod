package com.pvpmod.mixin;

import com.pvpmod.modules.WTap;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Suppresses movementForward for 2 ticks after an attack (WTap).
 * ShiftTap sneaking is handled directly via ClientTickEvents in ShiftTap.java.
 */
@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {

    @Inject(method = "tick", at = @At("RETURN"))
    private void pvpmod_onTickEnd(boolean slowDown, float f, CallbackInfo ci) {
        if (WTap.tick()) {
            // movementForward is a public field in Input (parent of KeyboardInput)
            ((Input)(Object)this).movementForward = 0f;
        }
    }
}
