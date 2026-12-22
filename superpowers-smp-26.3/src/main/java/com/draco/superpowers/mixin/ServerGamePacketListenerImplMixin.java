package com.draco.superpowers.mixin;

import com.draco.superpowers.data.ModAttachments;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class ServerGamePacketListenerImplMixin {
    @Inject(method = "aiStep", at = @At("HEAD"), require = 0)
    private void superpowerssmp$allowPhasingMovement(CallbackInfo ci) {
        if ((Object) this instanceof Player player && ModAttachments.get(player).isPhasing()) {
            player.noPhysics = true;
            Vec3 vel = player.getDeltaMovement();
            if (!player.isShiftKeyDown() && vel.y < 0.0) {
                player.setDeltaMovement(vel.x, 0.0, vel.z);
            }
        }
    }
}
