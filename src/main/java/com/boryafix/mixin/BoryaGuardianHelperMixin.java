package com.boryafix.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "com.boryaaddon.ai.BoryaGuardianHelper")
public class BoryaGuardianHelperMixin {

    // Перехватываем вызов getAttributeValue, но делаем это максимально безопасно
    @Redirect(
        method = "tickActivePlayerDefense",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getAttributeValue(Lnet/minecraft/registry/entry/RegistryEntry;)D"),
        require = 0 // Если метод не найдется, игра не вылетит, просто не применит патч
    )
    private double safeGetAttributeValue(LivingEntity entity, RegistryEntry<EntityAttribute> attribute) {
        try {
            // Пытаемся получить значение атрибута
            return entity.getAttributeValue(attribute);
        } catch (IllegalArgumentException e) {
            // Если атрибута нет (как в нашем случае), возвращаем 1.0
            // Это даст Боре возможность бить, но без краша
            return 1.0D;
        }
    }
}
