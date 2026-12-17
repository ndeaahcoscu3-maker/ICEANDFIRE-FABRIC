package com.github.alexthe666.citadel.animation;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.world.entity.Entity;

public class AnimationClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(AnimationHandler.PACKET_ID, (client, handler, buf, sender) -> {
            int entityId = buf.readInt();
            int index = buf.readInt();
            client.execute(() -> {
                if (client.level == null) {
                    return;
                }
                Entity entity = client.level.getEntity(entityId);
                if (entity instanceof IAnimatedEntity) {
                    IAnimatedEntity animated = (IAnimatedEntity) entity;
                    Animation[] animations = animated.getAnimations();
                    animated.setAnimation(index >= 0 && index < animations.length
                            ? animations[index] : IAnimatedEntity.NO_ANIMATION);
                    animated.setAnimationTick(0);
                }
            });
        });
    }
}
