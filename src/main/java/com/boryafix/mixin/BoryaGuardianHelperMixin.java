package com.boryafix.mixin;

import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.boryaaddon.ai.BoryaGuardianHelper")
public class BoryaGuardianHelperMixin {

    @Redirect(
        method = "tickActivePlayerDefense",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getAttributeValue(Lnet/minecraft/registry/entry/RegistryEntry;)D")
    )
    private double safeGetAttributeValue(LivingEntity entity, RegistryEntry<EntityAttribute> attribute) {
        // Проверяем, что это именно урон от атаки, и что атрибут существует
        if (attribute.matches(EntityAttributes.GENERIC_ATTACK_DAMAGE)) {
            var instance = entity.getAttributeInstance(attribute);
            return instance != null ? instance.getValue() : 0.0D;
        }
        return entity.getAttributeValue(attribute);
    }
}
