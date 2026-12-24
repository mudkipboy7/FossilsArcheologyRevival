package com.github.teamfossilsarcheology.fossil.client.renderer.entity;

import org.jetbrains.annotations.NotNull;

import com.github.teamfossilsarcheology.fossil.client.model.ToyBallModel;
import com.github.teamfossilsarcheology.fossil.entity.ToyBall;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class ToyBallRenderer extends ToyBaseRenderer<ToyBall> {

	public ToyBallRenderer(EntityRendererProvider.Context context) {
		super(context, new ToyBallModel(context.bakeLayer(ToyBallModel.LAYER)), 0.3f);
	}

	@Override
	public void render(ToyBall entity, float entityYaw, float partialTicks, PoseStack poseStack,
			MultiBufferSource buffer, int packedLight) {
		poseStack.pushPose();
		model.riding = entity.isPassenger();
		float yBodyRotDiff = Mth.rotLerp(partialTicks, entity.yRotO, entity.getYRot());
		float xRotDiff = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());
		setupRotations(poseStack, yBodyRotDiff);
		poseStack.scale(-1, -1, 1);
		poseStack.translate(0.0, -1.501f, 0.0);
		model.prepareMobModel(entity, 0, 0, partialTicks);
		model.setupAnim(entity, partialTicks, 0, 0, 0, xRotDiff);
		VertexConsumer vertexConsumer = buffer.getBuffer(model.renderType(_getTextureLocation(entity)));
		int m = OverlayTexture.pack(OverlayTexture.u(0), OverlayTexture.v(false));
		model.renderToBuffer(poseStack, vertexConsumer, packedLight, m, 1, 1, 1, 1);
		poseStack.popPose();
		super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
	}

	@Override
	public @NotNull ResourceLocation getTextureLocation(ToyBall entity) {
		return ToyBallModel.TEXTURE;
	}

	@Override
	public ResourceLocation _getTextureLocation(Entity entity) {
		return getTextureLocation((ToyBall) entity);
	}
}
