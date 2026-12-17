package org.sophia.slate_work.mixins;

import at.petrak.hexcasting.common.lib.hex.HexContinuationTypes;
import org.sophia.slate_work.registries.SlateWorksFrameRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HexContinuationTypes.class, remap = false)
public class MixinHexContinuationTypes {
    @Inject(method = "register", at = @At("TAIL"))
    private static void slate_work$afterRegister(CallbackInfo ci) {
        SlateWorksFrameRegistry.init();
    }
}
