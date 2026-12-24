package com.github.teamfossilsarcheology.fossil.recipe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;
import com.github.teamfossilsarcheology.fossil.item.ToyTetheredLogItem;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;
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

	private static boolean isValid(ItemStack stack) {
		if (stack.getItem() instanceof BlockItem blockItem) {
			String nameSpace = stack.getItem().arch$registryName().getNamespace();
			return ALLOW_ANY || (stack.is(ItemTags.WOODEN_SLABS) && nameSpace != "minecraft" && nameSpace != "fossil");

		}
		return false;
	}

	public static List<BlockItem> getValidIngredients() {
		List<BlockItem> valids = new ArrayList<>();
		// Iterates over every item in the game to find which ones are valid
		for (Iterator<Item> iter = BuiltInRegistries.ITEM.iterator(); iter.hasNext();) {
			Item item = iter.next();
			if (isValid(item.getDefaultInstance())) {
				valids.add((BlockItem) item);
			}
		}
		return valids;
	}

	public static List<ItemStack> getValidCraftableToys() {
		List<ItemStack> toys = new ArrayList<>();
		List<BlockItem> ingredients = getValidIngredients();
		for (Iterator<BlockItem> iter = ingredients.iterator(); iter.hasNext();) {
			BlockItem blockItem = iter.next();
			toys.add(ToyScratchingPostItem.CompatScratchingPost.getOfType(blockItem.getBlock()));
		}

		return toys;
	}

	public static ShapedRecipe getJEIREIRecipe(BlockItem blockItem) {
		ItemStack output = ToyScratchingPostItem.CompatScratchingPost.getOfType(blockItem.getBlock());
		Ingredient wool = Ingredient.of(ItemTags.WOOL);
		NonNullList<Ingredient> inputs = NonNullList.of(Ingredient.EMPTY, wool, wool, wool, wool,
				Ingredient.of(Items.STICK), wool, Ingredient.EMPTY, Ingredient.of(blockItem), Ingredient.EMPTY);
		return new ShapedRecipe(
				FossilMod.location(
						"compat_scratching_post_" + blockItem.arch$registryName().toString().replace(':', '-')),
				"", CraftingBookCategory.MISC, 3, 3, inputs, output);
	}

}
