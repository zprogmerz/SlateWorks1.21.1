package org.sophia.slate_work.mixins;

import at.petrak.hexcasting.common.lib.HexAttributes;
import org.sophia.slate_work.registries.SlateWorksAttributeRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HexAttributes.class, remap = false)
public class MixinHexAttributes {
    @Inject(method = "register", at = @At("TAIL"))
    private static void slate_work$afterRegister(CallbackInfo ci) {
        SlateWorksAttributeRegistry.init();
    }
}
