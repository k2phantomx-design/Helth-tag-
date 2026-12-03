package com.example.healthtag.mixin;

import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class PlayerRendererMixin {

    @Inject(
        method = "updateRenderState(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;F)V",
        at = @At("TAIL")
    )
    private void healthtag$showHealth(Entity entity, EntityRenderState state, float tickProgress, CallbackInfo ci) {
        if (!(entity instanceof PlayerEntity)) return;
        if (!(state instanceof PlayerEntityRenderState)) return;
        if (state.displayName == null) return;

        int hp = (int) Math.ceil(((LivingEntity) entity).getHealth());
        state.displayName = Text.empty()
            .append(state.displayName)
            .append(" ")
            .append(Text.literal(hp + " \u2764").formatted(Formatting.RED));
    }
}
