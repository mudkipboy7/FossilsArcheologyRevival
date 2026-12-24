package com.github.teamfossilsarcheology.fossil.client.renderer.entity;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

import org.lwjgl.opengl.GL11;

import com.github.teamfossilsarcheology.fossil.client.renderer.RendererFabricFix;
import com.github.teamfossilsarcheology.fossil.entity.ToyBase;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public abstract class ToyBaseRenderer<T extends ToyBase> extends EntityRenderer<T> implements RendererFabricFix {
	protected final EntityModel<T> model;
	public static Map<Block, Integer> ITEM_COLORS = new HashMap<>();

	protected ToyBaseRenderer(EntityRendererProvider.Context context, EntityModel<T> model, float f) {
		super(context);
		this.model = model;
		this.shadowRadius = f;
	}

	protected void setupRotations(PoseStack poseStack, float rotationYaw) {
		poseStack.mulPose(Axis.YP.rotationDegrees(180 - rotationYaw));
	}

	@Override
	protected boolean shouldShowName(T entity) {
		return false;
	}

	public static ResourceLocation getBlockTextureLocation(BlockState state, Direction direction, int index) {
		List<BakedQuad> x = Minecraft.getInstance().getBlockRenderer().getBlockModel(state).getQuads(state, direction,
				RandomSource.create());
		if (x.size() <= index)
			return new ResourceLocation("textures/block/black_concrete.png");
		ResourceLocation location = x.get(index).getSprite().contents().name();
		return new ResourceLocation(location.getNamespace() + ":" + "textures/" + location.getPath() + ".png");
	}

	public static int getAverageColorOfBlock(Block block) {
		if (ITEM_COLORS.containsKey(block)) {
			return ITEM_COLORS.get(block);
		}
		if (block != null) {
			int color = block.defaultMapColor().col;

			ResourceLocation location = getBlockTextureLocation(block.defaultBlockState(), Direction.NORTH, 0);
			BufferedImage image = getBufferedImage("assets/" + location.getNamespace() + "/" + location.getPath());
			if (image != null) {

				int[] pixels = new int[image.getWidth() * image.getHeight() * 4];
				pixels = image.getRGB(0, 0, image.getWidth(), image.getHeight(), null, 0, image.getWidth());
				int redness = 0;
				int greenness = 0;
				int blueness = 0;
				for (int i = 0; i < pixels.length; i++) {
					redness += (pixels[i] & 0xFF0000) >> 16;
					greenness += (pixels[i] & 0xFF00) >> 8;
					blueness += (pixels[i] & 0xFF);
				}
				redness = redness / pixels.length;
				greenness = greenness / pixels.length;
				blueness = blueness / pixels.length;
				color = new Color(redness, greenness, blueness, 1).getRGB();
				//System.out.println(color);

			}
			ITEM_COLORS.put(block, color);
		}
		return 0xffffff;
	}

	private static BufferedImage getBufferedImage(String path) {
		InputStream inputStream = ToyBaseRenderer.class.getClassLoader().getResourceAsStream(path);
		BufferedImage bufferedImage = null;
		try {
			bufferedImage = ImageIO.read(inputStream);
		} catch (IOException e) {
			return null;
		}
		return bufferedImage;
	}
}
