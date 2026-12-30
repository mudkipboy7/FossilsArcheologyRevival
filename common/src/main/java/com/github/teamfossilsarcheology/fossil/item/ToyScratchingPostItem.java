package com.github.teamfossilsarcheology.fossil.item;

import org.jetbrains.annotations.NotNull;

import com.github.teamfossilsarcheology.fossil.client.renderer.entity.ToyBaseRenderer;
import com.github.teamfossilsarcheology.fossil.entity.ModEntities;
import com.github.teamfossilsarcheology.fossil.entity.ToyScratchingPost;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ToyScratchingPostItem extends Item {
	private final String type;

	public ToyScratchingPostItem(String type, Properties properties) {
		super(properties);
		this.type = type;
	}

	protected String getType(ItemStack itemStack) {
		return type;

	}

	@Override
	public @NotNull InteractionResult useOn(UseOnContext context) {
		BlockPlaceContext context1 = new BlockPlaceContext(context);
		Level level = context.getLevel();
		BlockPos blockPos = context1.getClickedPos();
		if (!context1.canPlace()) {
			return InteractionResult.FAIL;
		}
		if (context.getClickedFace() != Direction.UP || !level.getBlockState(blockPos).canBeReplaced(context1)
				|| !level.getBlockState(blockPos.above()).canBeReplaced(context1)) {
			return InteractionResult.FAIL;
		}
		Vec3 blockCenter = Vec3.atBottomCenterOf(blockPos);
		AABB aABB = ModEntities.TOY_SCRATCHING_POST.get().getDimensions().makeBoundingBox(blockCenter.x(),
				blockCenter.y(), blockCenter.z());
		if (!level.noCollision(null, aABB) || !level.getEntities(null, aABB).isEmpty()) {
			return InteractionResult.FAIL;
		}
		if (level instanceof ServerLevel serverLevel) {
			ToyScratchingPost entity = ModEntities.TOY_SCRATCHING_POST.get().create(serverLevel);
			if (entity == null) {
				return InteractionResult.FAIL;
			}
			String type = getType(context.getItemInHand());
			entity.setWoodType(type != null ? type : WoodType.OAK.name());
			entity.moveTo(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5, 0, 0);
			level.addFreshEntity(entity);
		}
		context.getItemInHand().shrink(1);
		return InteractionResult.sidedSuccess(level.isClientSide);
	}

	public static class CompatScratchingPost extends ToyScratchingPostItem {

		public CompatScratchingPost(Properties properties) {
			super(null, properties);
		}

		public static ItemStack getOfType(Block block) {
			return getOfType(block == null ? "" : block.arch$registryName().toString());
		}

		public static ItemStack getOfType(String string) {
			ItemStack itemStack = ModItems.TOY_SCRATCHING_POST_COMPAT.get().getDefaultInstance();
			if (string != null && !string.isEmpty()) {
				CompoundTag nbt = new CompoundTag();
				nbt.putString("block", string);
				itemStack.setTag(nbt);
			}
			return itemStack;

		}

		public static Block getTypeOf(ItemStack itemStack) {
			if (itemStack.getItem() instanceof CompatScratchingPost && itemStack.getTag() != null
					&& itemStack.getTag().contains("block")) {
				ResourceLocation key = new ResourceLocation(itemStack.getTag().getString("block"));
				if (BuiltInRegistries.BLOCK.containsKey(key))
					return BuiltInRegistries.BLOCK.get(key);
			}
			return Blocks.AIR;

		}

		@Override
		public Component getName(ItemStack itemStack) {
			Block block = getTypeOf(itemStack);
			String desc = block == null ? "NULL" : block.getDescriptionId();
			return Component.translatable(desc).append(" Scratching Post");
		}

		@Override
		protected String getType(ItemStack itemStack) {
			return getTypeOf(itemStack).arch$registryName().toString();
		}
	}
}
