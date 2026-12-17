package org.sophia.slate_work.mixins;

import at.petrak.hexcasting.common.lib.hex.HexActions;
import org.sophia.slate_work.registries.SlateWorksPatternRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HexActions.class, remap = false)
public class MixinHexActions {
    @Inject(method = "register", at = @At("TAIL"))
    private static void slate_work$afterRegister(CallbackInfo ci) {
        SlateWorksPatternRegistry.init();
    }
}
