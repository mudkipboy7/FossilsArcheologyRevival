package com.github.teamfossilsarcheology.fossil.compat.jei;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;
import com.github.teamfossilsarcheology.fossil.recipe.CompatScratchingPostRecipe;

import mezz.jei.api.helpers.IStackHelper;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;

public class CompatScratchingPostJEI implements IIngredientSubtypeInterpreter<ItemStack> {
	public static final CompatScratchingPostJEI INSTANCE = new CompatScratchingPostJEI();

	@Override
	public String apply(ItemStack ingredient, UidContext context) {
		return ToyScratchingPostItem.CompatScratchingPost.getTypeOf(ingredient).arch$registryName().toString();
	}

	public static List<CraftingRecipe> createRecipes(IStackHelper stackHelper) {
		List<CraftingRecipe> list = new ArrayList<>();
		List<BlockItem> validIngredients = CompatScratchingPostRecipe.getValidIngredients();
		for (Iterator<BlockItem> iter = validIngredients.iterator(); iter.hasNext();) {
			list.add(CompatScratchingPostRecipe.getJEIREIRecipe(iter.next()));
		}
		return list;

	}
}
