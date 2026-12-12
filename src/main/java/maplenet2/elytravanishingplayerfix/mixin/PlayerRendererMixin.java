package maplenet2.elytravanishingplayerfix.mixin;

import maplenet2.elytravanishingplayerfix.GlideAngle;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** Limits what Minecraft passes to {@code Math.acos} when it rotates a gliding player. */
@Mixin(PlayerRenderer.class)
abstract class PlayerRendererMixin {
    // require = 0: if another mod has already replaced this call, leave it alone rather than crash.
    @ModifyArg(
            method = "setupRotations(Lnet/minecraft/client/player/AbstractClientPlayer;Lcom/mojang/blaze3d/vertex/PoseStack;FFFF)V",
            at = @At(value = "INVOKE", target = "Ljava/lang/Math;acos(D)D"),
            require = 0)
    private double elytravanishingplayerfix$limitCosine(double cosine) {
        return GlideAngle.limitCosine(cosine);
    }
}
