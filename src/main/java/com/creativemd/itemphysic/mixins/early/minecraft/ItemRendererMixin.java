package com.creativemd.itemphysic.mixins.early.minecraft;

import net.minecraft.client.renderer.ItemRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @Inject(
        method = "renderOverlays",
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/opengl/GL11;glEnable(I)V",
            shift = At.Shift.BEFORE,
            remap = false),
        require = 1)
    private void galacticraft$onRenderOverlays(float partialTicks, CallbackInfo callbackInfo) {}
}
