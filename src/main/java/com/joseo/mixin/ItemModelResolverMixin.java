package com.joseo.mixin;

import com.joseo.JoseoMod;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelResolver.class)
public class ItemModelResolverMixin {
    // Solo cambia lo que se dibuja: usa una copia, tu objeto no se toca
    @ModifyVariable(method = "appendItemLayers", at = @At("HEAD"), argsOnly = true)
    private ItemStack joseo$texturas(ItemStack stack) {
        String model = null;
        if (JoseoMod.faca && stack.is(ItemTags.SWORDS)) {
            model = "faca";
        } else if (JoseoMod.rosario && stack.is(Items.TOTEM_OF_UNDYING)) {
            model = "rosario";
        } else if (JoseoMod.lean && stack.is(Items.WATER_BUCKET)) {
            model = "lean_bucket";
        }
        if (model == null) {
            return stack;
        }
        ItemStack copy = stack.copy();
        copy.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("joseo", model));
        return copy;
    }
}
