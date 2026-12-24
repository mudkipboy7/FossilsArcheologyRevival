package com.github.teamfossilsarcheology.fossil.recipe;

import java.util.List;

import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;
import com.github.teamfossilsarcheology.fossil.item.ToyTetheredLogItem;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;

public class CompatTetheredLogRecipe extends CustomRecipe {
	private static final boolean ALLOW_ANY = false;
	public CompatTetheredLogRecipe(ResourceLocation id, CraftingBookCategory category) {
		super(id, category);
	}

	@Override
	public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
		ItemStack ingredient = container.getItem(7);
		if (isValid(ingredient))
			return ToyTetheredLogItem.CompatTetheredLog.getOfType(((BlockItem) ingredient.getItem()).getBlock());
		return null;
	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return width >= 1 && height >= 3;
	}

	@Override
	public RecipeSerializer<?> getSerializer() {
		return ModRecipes.COMPAT_TETHERED_LOG.get();
	}

	@Override
	public boolean matches(CraftingContainer container, Level level) {
		/*
		 * This is probably a really stupid way to do this but I'm too tired to come up
		 * with a better way. I'll probably fix it later.
		 */
		ItemStack string1 = container.getItem(1);
		ItemStack string2 = container.getItem(4);
		ItemStack log = container.getItem(7);
		if (string1.is(Items.STRING) && string2.is(Items.STRING) && log.getItem() instanceof BlockItem
				&& isValid(log)) {
			return true;
		}
		return false;
	}

	public static boolean isValid(ItemStack stack) {
		if (stack.getItem() instanceof BlockItem blockItem) {
			String nameSpace = stack.getItem().arch$registryName().getNamespace();
			return ALLOW_ANY || (stack.is(ItemTags.LOGS) && nameSpace != "minecraft" && nameSpace  != "fossil");

		}
		return false;
	}
}
