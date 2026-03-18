package com.pvpmod.mixin;

import com.pvpmod.modules.ShiftTap;
import com.pvpmod.modules.WTap;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks into {@link ClientPlayerInteractionManager#attackEntity} so that
 * every time the local player hits any entity:
 *
 *  • {@link WTap#onAttack()}    is called → starts the 2-tick W-release.
 *  • {@link ShiftTap#onAttack()} is called → starts the 4-tick Shift-hold
 *    (ShiftTap ignores the call internally if the module is disabled).
 */
@Mixin(ClientPlayerInteractionManager.class)
public class InteractionManagerMixin {

    @Inject(method = "attackEntity", at = @At("HEAD"))
    private void pvpmod_onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        WTap.onAttack();
        ShiftTap.onAttack();
    }
}
