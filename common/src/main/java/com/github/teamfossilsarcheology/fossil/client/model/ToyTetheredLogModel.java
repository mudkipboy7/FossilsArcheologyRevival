package com.github.teamfossilsarcheology.fossil.client.model;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.github.teamfossilsarcheology.fossil.entity.ToyBase;
import com.github.teamfossilsarcheology.fossil.entity.ToyTetheredLog;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Map;
import java.util.stream.Collectors;

public class ToyTetheredLogModel extends EntityModel<ToyTetheredLog> {
	// This should prevent wood types from other mods
	public static final Map<String, ResourceLocation> TEXTURES = WoodType.values().filter(ToyBase::isVanillaWood)
			.collect(Collectors.toMap(WoodType::name,
					woodType -> FossilMod.location("textures/entity/toy/log_swing_" + woodType.name() + ".png")));

	public static final ResourceLocation COMPAT_TEXTURE = FossilMod
			.location("textures/entity/toy/log_swing_compat.png");

	private final ModelPart model = createBodyLayer(64, 32).bakeRoot();
	private final ModelPart compatModel = createBodyLayer(16, 16).bakeRoot();

	private final ModelPart rope1 = model.getChild("rope1");

	public static LayerDefinition createBodyLayer(int xSize, int ySize) {
		MeshDefinition meshDefinition = new MeshDefinition();
		PartDefinition root = meshDefinition.getRoot();

		PartDefinition rope1 = root.addOrReplaceChild("rope1", CubeListBuilder.create().addBox(-1, 0, -1, 2, 5, 2),
				PartPose.offset(0, -9, 0));
		PartDefinition rope2 = rope1.addOrReplaceChild("rope2", CubeListBuilder.create().addBox(-1, 0, -1, 2, 5, 2),
				PartPose.offset(0, 5, 0));
		PartDefinition rope3 = rope2.addOrReplaceChild("rope3", CubeListBuilder.create().addBox(-1, 0, -1, 2, 5, 2),
				PartPose.offset(0, 5, 0));

		rope3.addOrReplaceChild("log", CubeListBuilder.create().addBox(-4, 0, -4, 8, 16, 8), PartPose.offset(0, 5, 0));

		return LayerDefinition.create(meshDefinition, xSize, ySize);
	}

	@Override
	public void setupAnim(ToyTetheredLog entity, float partialTick, float limbSwingAmount, float ageInTicks,
			float netHeadYaw, float headPitch) {
		float rot = 0;
		if (entity.animationPlaying) {
			float tick = entity.animationTick + partialTick;
			rot = (float) (0.5 * Mth.sin(tick * 0.5f) / Math.exp(tick / 10));
		}
		rope1.xRot = rot * entity.animationX;
		rope1.zRot = rot * entity.animationZ;
	}

	@Override
	public void renderToBuffer(PoseStack stack, VertexConsumer buffer, int packedLight, int packedOverlay, float r,
			float g, float b, float alpha) {
		model.getChild("rope1").render(stack, buffer, packedLight, packedOverlay, r, g, b, alpha);
	}

	public void renderLog(PoseStack stack, VertexConsumer buffer, int packedLight, int packedOverlay,
			boolean isCompat) {
		if (isCompat) {
			compatModel.getChild("rope1").getChild("rope2").getChild("rope3").getChild("log").render(stack, buffer,
					packedLight, packedOverlay, 1, 1, 1, 1);
		}
	}
}
