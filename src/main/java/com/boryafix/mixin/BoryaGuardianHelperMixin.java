package com.boryafix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(targets = "com.boryaaddon.ai.BoryaGuardianHelper")
public class BoryaGuardianHelperMixin {

    /**
     * @author BoryaFix
     * @reason Отключаем проблемный метод полностью, чтобы предотвратить краш
     */
    @Overwrite
    public void tickActivePlayerDefense() {
        // Ничего не делаем. Просто выходим.
    }
}
