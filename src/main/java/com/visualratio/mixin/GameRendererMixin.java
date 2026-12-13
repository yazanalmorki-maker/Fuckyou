package com.visualratio.mixin;

import com.visualratio.VisualRatio;
import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    // Only the world projection (renderWorld). The hand uses its own call in renderHand.
    @Redirect(method = "renderWorld", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/GameRenderer;getBasicProjectionMatrix(F)Lorg/joml/Matrix4f;"))
    private Matrix4f visualratio$stretchWorld(GameRenderer renderer, float fov) {
        Matrix4f matrix = renderer.getBasicProjectionMatrix(fov);
        matrix.m00(matrix.m00() * VisualRatio.stretch);
        return matrix;
    }
}
