package com.github.alexthe666.citadel.animation;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.apache.commons.lang3.ArrayUtils;

public enum AnimationHandler {
    INSTANCE;

    public static final ResourceLocation PACKET_ID = new ResourceLocation("iceandfire", "animation");

    public <T extends Entity & IAnimatedEntity> void sendAnimationMessage(T entity, Animation animation) {
        if (entity.level.isClientSide) {
            return;
        }
        entity.setAnimation(animation);
        int index = ArrayUtils.indexOf(entity.getAnimations(), animation);
        for (ServerPlayer player : PlayerLookup.all(entity.level.getServer())) {
            FriendlyByteBuf buf = PacketByteBufs.create();
            buf.writeInt(entity.getId());
            buf.writeInt(index);
            ServerPlayNetworking.send(player, PACKET_ID, buf);
        }
    }

    public <T extends Entity & IAnimatedEntity> void updateAnimations(T entity) {
        if (entity.getAnimation() == null) {
            entity.setAnimation(IAnimatedEntity.NO_ANIMATION);
            return;
        }
        if (entity.getAnimation() == IAnimatedEntity.NO_ANIMATION) {
            return;
        }
        if (entity.getAnimationTick() == 0) {
            sendAnimationMessage(entity, entity.getAnimation());
        }
        if (entity.getAnimationTick() < entity.getAnimation().getDuration()) {
            entity.setAnimationTick(entity.getAnimationTick() + 1);
        }
        if (entity.getAnimationTick() == entity.getAnimation().getDuration()) {
            entity.setAnimationTick(0);
            entity.setAnimation(IAnimatedEntity.NO_ANIMATION);
        }
    }
}
