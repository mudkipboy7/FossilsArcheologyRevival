package com.github.teamfossilsarcheology.fossil.item;

import org.jetbrains.annotations.NotNull;

import com.github.teamfossilsarcheology.fossil.client.renderer.entity.ToyBaseRenderer;
import com.github.teamfossilsarcheology.fossil.entity.ModEntities;
import com.github.teamfossilsarcheology.fossil.entity.ToyTetheredLog;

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

public class ToyTetheredLogItem extends Item {
	private final String type;

	public ToyTetheredLogItem(String type, Properties properties) {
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
		BlockPos blockPos = context.getClickedPos();
		if (context.getClickedFace() != Direction.DOWN || !level.getBlockState(blockPos.below()).canBeReplaced(context1)
				|| !level.getBlockState(blockPos.below(2)).canBeReplaced(context1)) {
			return InteractionResult.FAIL;
		}
		Vec3 vec3 = new Vec3(blockPos.getX() + 0.5, blockPos.getY() - 1.95, blockPos.getZ() + 0.5);
		AABB aABB = ModEntities.TOY_TETHERED_LOG.get().getDimensions().makeBoundingBox(vec3.x(), vec3.y(), vec3.z());
		if (!level.noCollision(null, aABB) || !level.getEntities(null, aABB).isEmpty()) {
			return InteractionResult.FAIL;
		}
		if (level instanceof ServerLevel serverLevel) {
			ToyTetheredLog entity = ModEntities.TOY_TETHERED_LOG.get().create(serverLevel);
			if (entity == null) {
				return InteractionResult.FAIL;
			}
			String type = getType(context.getItemInHand());
			entity.setWoodType(type != null ? type : WoodType.OAK.name());
			entity.moveTo(blockPos.getX() + 0.5, blockPos.getY() - 1.95, blockPos.getZ() + 0.5, 0, 0);
			level.addFreshEntity(entity);
		}
		context.getItemInHand().shrink(1);
		return InteractionResult.sidedSuccess(level.isClientSide);
	}

	public static class CompatTetheredLog extends ToyTetheredLogItem {
		public CompatTetheredLog(Properties properties) {
			super(null, properties);
		}

		public static ItemStack getOfType(Block block) {
			return getOfType(block == null ? "" : block.arch$registryName().toString());
		}

		public static ItemStack getOfType(String string) {
			ItemStack itemStack = ModItems.TOY_TETHERED_LOG_COMPAT.get().getDefaultInstance();
			if (string != null && !string.isEmpty()) {
				CompoundTag nbt = new CompoundTag();
				nbt.putString("block", string);
				itemStack.setTag(nbt);
			}
			return itemStack;

		}

		public static Block getTypeOf(ItemStack itemStack) {
			if (itemStack.getItem() instanceof CompatTetheredLog && itemStack.getTag() != null
					&& itemStack.getTag().contains("block")) {
				ResourceLocation x = new ResourceLocation(itemStack.getTag().getString("block"));
				if (BuiltInRegistries.BLOCK.containsKey(x))
					return BuiltInRegistries.BLOCK.get(x);
			}
			return Blocks.AIR;

		}

		@Override
		public Component getName(ItemStack itemStack) {
			Block block = getTypeOf(itemStack);
			String desc = block == null ? "NULL" : block.getDescriptionId();
			return Component.literal("Tethered ").append(Component.translatable(desc));
		}

		@Override
		protected String getType(ItemStack itemStack) {
			return getTypeOf(itemStack).arch$registryName().toString();
		}

	}
}
