package com.github.teamfossilsarcheology.fossil.client.renderer.entity;

import org.jetbrains.annotations.NotNull;

import com.github.teamfossilsarcheology.fossil.client.model.ToyScratchingPostModel;
import com.github.teamfossilsarcheology.fossil.client.model.ToyTetheredLogModel;
import com.github.teamfossilsarcheology.fossil.entity.ToyTetheredLog;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class ToyTetheredLogRenderer extends ToyBaseRenderer<ToyTetheredLog> {

	public ToyTetheredLogRenderer(EntityRendererProvider.Context context) {
		super(context, new ToyTetheredLogModel(), 0.4f);
	}

	@Override
	public void render(ToyTetheredLog entity, float entityYaw, float partialTicks, PoseStack poseStack,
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
		((ToyTetheredLogModel) model).renderToBuffer(poseStack, vertexConsumer, packedLight, m, 1, 1, 1, 1);
		VertexConsumer postConsumer = buffer.getBuffer(model.renderType(getLogLocation(entity)));
		((ToyTetheredLogModel) model).renderLog(poseStack, postConsumer, packedLight, m, isCustomTexture(entity));
		poseStack.popPose();
		super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
	}

	@Override
	protected void setupRotations(PoseStack poseStack, float rotationYaw) {
	}

	private boolean isCustomTexture(ToyTetheredLog entity) {
		return !ToyTetheredLogModel.TEXTURES.containsKey(entity.getWoodTypeName());
	}

	public @NotNull ResourceLocation getLogLocation(ToyTetheredLog entity) {
		if (isCustomTexture(entity)) {
			return getBlockTextureLocation(
					BuiltInRegistries.BLOCK.get(new ResourceLocation(entity.getWoodTypeName())).defaultBlockState(),
					Direction.NORTH, 0);
		}
		return ToyScratchingPostModel.TEXTURES.get(entity.getWoodTypeName());
	}

	@Override
	public @NotNull ResourceLocation getTextureLocation(ToyTetheredLog entity) {
		if (!ToyTetheredLogModel.TEXTURES.containsKey(entity.getWoodTypeName())) {
			return ToyTetheredLogModel.COMPAT_TEXTURE;
		}
		return ToyTetheredLogModel.TEXTURES.get(entity.getWoodTypeName());
	}

	@Override
	public ResourceLocation _getTextureLocation(Entity entity) {
		return getTextureLocation((ToyTetheredLog) entity);
	}
}
