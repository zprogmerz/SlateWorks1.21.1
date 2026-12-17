package org.sophia.slate_work.mixins;

import at.petrak.hexcasting.common.lib.hex.HexImageComponents;
import org.sophia.slate_work.registries.SlateWorksImageComponents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HexImageComponents.class, remap = false)
public class MixinHexImageComponents {
    @Inject(method = "register", at = @At("TAIL"))
    private static void slate_work$afterRegister(CallbackInfo ci) {
        SlateWorksImageComponents.init();
    }
}
