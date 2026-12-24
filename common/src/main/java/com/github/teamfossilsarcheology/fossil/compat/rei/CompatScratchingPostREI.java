package com.github.teamfossilsarcheology.fossil.compat.rei;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;
import com.github.teamfossilsarcheology.fossil.item.ToyTetheredLogItem;
import com.github.teamfossilsarcheology.fossil.recipe.CompatScratchingPostRecipe;

import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.plugin.client.categories.crafting.filler.CraftingRecipeFiller;
import me.shedaniel.rei.plugin.common.displays.crafting.DefaultCustomDisplay;
import me.shedaniel.rei.plugin.common.displays.crafting.DefaultShapedDisplay;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.FireworkRocketRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;

public class CompatScratchingPostREI implements CraftingRecipeFiller<CompatScratchingPostRecipe> {

	@Override
	public Collection<Display> apply(CompatScratchingPostRecipe recipe) {
		List<Display> displays = new ArrayList<>();
		BuiltInRegistries.ITEM.forEach(item -> {
			if (CompatScratchingPostRecipe.isValid(item.getDefaultInstance())) {
				displays.add(new DefaultShapedDisplay(makeRecipe((BlockItem) item)));
			}
		});
		return displays;
	}

	private static ShapedRecipe makeRecipe(BlockItem blockItem) {
		ItemStack output = ToyScratchingPostItem.CompatScratchingPost.getOfType(blockItem.getBlock());
		Ingredient wool = Ingredient.of(ItemTags.WOOL);
		NonNullList<Ingredient> inputs = NonNullList.of(Ingredient.EMPTY, wool, wool, wool, wool,
				Ingredient.of(Items.STICK), wool, Ingredient.EMPTY, Ingredient.of(blockItem), Ingredient.EMPTY);
		return new ShapedRecipe(
				FossilMod.location("compat_scratching_post_" + blockItem.arch$registryName().toString().replace(':', '-')),
				"", CraftingBookCategory.MISC, 3, 3, inputs, output);
	}
	
	@Override
	public Class<CompatScratchingPostRecipe> getRecipeClass() {
		return CompatScratchingPostRecipe.class;
	}

}
