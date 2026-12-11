package com.boryafix.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.boryaaddon.ai.BoryaGuardianHelper")
public class BoryaGuardianHelperMixin {

    // Перехватываем вызов getAttributeValue для урона
    @Redirect(
        method = "tickActivePlayerDefense",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getAttributeValue(Lnet/minecraft/entity/attribute/EntityAttribute;)D")
    )
    private double safeGetAttributeValue(LivingEntity entity, net.minecraft.entity.attribute.EntityAttribute attribute) {
        if (attribute == EntityAttributes.GENERIC_ATTACK_DAMAGE) {
            var instance = entity.getAttributeInstance(attribute);
            return instance != null ? instance.getValue() : 1.0D; // Если нет атрибута, даем урон 1.0
        }
        return entity.getAttributeValue(attribute);
    }
}
