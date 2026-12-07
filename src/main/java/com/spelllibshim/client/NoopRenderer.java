package com.spelllibshim.client;

import com.gametechbc.spelllib.entity.GSLScreenShakeEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class NoopRenderer extends EntityRenderer<GSLScreenShakeEntity> {
    public NoopRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(GSLScreenShakeEntity entity, float yaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        // intentionally renders nothing
    }

    @Override
    public ResourceLocation getTextureLocation(GSLScreenShakeEntity entity) {
        return ResourceLocation.withDefaultNamespace("textures/misc/forcefield.png");
    }
}
