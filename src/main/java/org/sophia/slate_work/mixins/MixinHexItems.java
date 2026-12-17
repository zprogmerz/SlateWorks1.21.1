package org.sophia.slate_work.mixins;

import at.petrak.hexcasting.common.lib.HexItems;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import org.sophia.slate_work.registries.SlateWorksAttributeRegistry;
import org.sophia.slate_work.registries.SlateWorksBlockRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HexItems.class, remap = false)
public class MixinHexItems {
    @Inject(method = "register", at = @At("TAIL"))
    private static void slate_work$afterRegisterItems(CallbackInfo ci) {
        SlateWorksAttributeRegistry.init();
        SlateWorksBlockRegistry.init();
        ItemStorage.SIDED.registerSelf(SlateWorksBlockRegistry.STORAGE_LOCI_ENTITY);
        ItemStorage.SIDED.registerSelf(SlateWorksBlockRegistry.HOTBAR_LOCI_ENTITY);
    }
}
