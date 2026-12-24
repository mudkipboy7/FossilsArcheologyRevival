package com.github.teamfossilsarcheology.fossil.recipe;

import java.util.List;

import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;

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

public class CompatScratchingPostRecipe extends CustomRecipe {

	private static final boolean ALLOW_ANY = false;

	public CompatScratchingPostRecipe(ResourceLocation id, CraftingBookCategory category) {
		super(id, category);
	}

	@Override
	public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
		ItemStack ingredient = container.getItem(7);
		if (isValid(ingredient))
			return ToyScratchingPostItem.CompatScratchingPost.getOfType(((BlockItem) ingredient.getItem()).getBlock());
		return null;
	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return width >= 3 && height >= 3;
	}

	@Override
	public RecipeSerializer<?> getSerializer() {
		return ModRecipes.COMPAT_SCRATCHING_POST.get();
	}

	@Override
	public boolean matches(CraftingContainer container, Level level) {
		ItemStack ingredient = container.getItem(7);

		if (container.getItem(0).is(ItemTags.WOOL) && container.getItem(1).is(ItemTags.WOOL)
				&& container.getItem(2).is(ItemTags.WOOL) && container.getItem(3).is(ItemTags.WOOL)
				&& container.getItem(4).is(Items.STICK) && container.getItem(5).is(ItemTags.WOOL)
				&& container.getItem(6).isEmpty() && container.getItem(8).isEmpty()) {

			return isValid(ingredient);
		}

		return false;
	}

	public static boolean isValid(ItemStack stack) {
		if (stack.getItem() instanceof BlockItem blockItem) {
			String nameSpace = stack.getItem().arch$registryName().getNamespace();
			return ALLOW_ANY || (stack.is(ItemTags.WOODEN_SLABS) && nameSpace != "minecraft" && nameSpace != "fossil");

		}
		return false;
	}
}
