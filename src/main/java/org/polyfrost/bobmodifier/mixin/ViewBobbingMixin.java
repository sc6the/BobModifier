package org.polyfrost.bobmodifier.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.entity.player.EntityPlayer;
import org.polyfrost.bobmodifier.config.BobConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class ViewBobbingMixin {

    @Shadow @Final private Minecraft mc;

    @Unique private float bobmod$savedYaw;
    @Unique private float bobmod$savedPrevYaw;
    @Unique private float bobmod$savedPitch;
    @Unique private float bobmod$savedPrevPitch;

    /**
     * Scale bobbing amplitudes before vanilla math runs. Vanilla uses {@code cameraYaw} (translate/roll)
     * and {@code cameraPitch} (pitch tilt); both must be scaled for overall intensity.
     */
    @Inject(method = "setupViewBobbing", at = @At("HEAD"))
    private void bobmod$scaleStart(float partialTicks, CallbackInfo ci) {
        if (!(mc.getRenderViewEntity() instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) mc.getRenderViewEntity();

        bobmod$savedYaw = player.cameraYaw;
        bobmod$savedPrevYaw = player.prevCameraYaw;
        bobmod$savedPitch = player.cameraPitch;
        bobmod$savedPrevPitch = player.prevCameraPitch;

        boolean thirdPerson = mc.gameSettings.thirdPersonView != 0;
        float pct = thirdPerson ? BobConfig.thirdPersonBobStrength : BobConfig.firstPersonBobStrength;
        float scale = pct / 100f;
        player.cameraYaw *= scale;
        player.prevCameraYaw *= scale;
        player.cameraPitch *= scale;
        player.prevCameraPitch *= scale;
    }

    @Inject(method = "setupViewBobbing", at = @At("RETURN"))
    private void bobmod$scaleEnd(float partialTicks, CallbackInfo ci) {
        if (!(mc.getRenderViewEntity() instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) mc.getRenderViewEntity();

        player.cameraYaw = bobmod$savedYaw;
        player.prevCameraYaw = bobmod$savedPrevYaw;
        player.cameraPitch = bobmod$savedPitch;
        player.prevCameraPitch = bobmod$savedPrevPitch;
    }
}
