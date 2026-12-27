package com.joseo.mixin;

import com.joseo.JoseoMod;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BiomeColors.class)
public class BiomeColorsMixin {
    @Inject(method = "getAverageWaterColor", at = @At("HEAD"), cancellable = true)
    private static void joseo$aguaMorada(BlockAndTintGetter level, BlockPos pos,
                                         CallbackInfoReturnable<Integer> cir) {
        if (JoseoMod.lean) {
            cir.setReturnValue(0x8A2BE2);
        }
    }
}
