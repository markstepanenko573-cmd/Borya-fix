package com.boryafix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.boryaaddon.ai.BoryaGuardianHelper")
public class BoryaGuardianHelperMixin {

    @Inject(method = "tickActivePlayerDefense", at = @At("HEAD"), cancellable = true)
    private void cancelTickActivePlayerDefense(CallbackInfo ci) {
        ci.cancel();
    }
}
