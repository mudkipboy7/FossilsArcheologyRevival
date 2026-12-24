package com.github.teamfossilsarcheology.fossil.compat.rei;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;
import com.github.teamfossilsarcheology.fossil.item.ToyTetheredLogItem;
import com.github.teamfossilsarcheology.fossil.recipe.CompatScratchingPostRecipe;
import com.github.teamfossilsarcheology.fossil.recipe.CompatTetheredLogRecipe;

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

public class CompatTetheredLogREI implements CraftingRecipeFiller<CompatTetheredLogRecipe> {

	@Override
	public Collection<Display> apply(CompatTetheredLogRecipe recipe) {
		List<Display> displays = new ArrayList<>();
		BuiltInRegistries.ITEM.forEach(item -> {
			if (CompatTetheredLogRecipe.isValid(item.getDefaultInstance())) {
				displays.add(new DefaultShapedDisplay(makeRecipe((BlockItem) item)));
			}
		});
		return displays;
	}

	private static ShapedRecipe makeRecipe(BlockItem blockItem) {
		ItemStack output = ToyTetheredLogItem.CompatTetheredLog.getOfType(blockItem.getBlock());
		NonNullList<Ingredient> inputs = NonNullList.of(Ingredient.EMPTY, Ingredient.of(Items.STRING),
				Ingredient.of(Items.STRING), Ingredient.of(blockItem));
		return new ShapedRecipe(
				FossilMod.location("compat_tethered_log_" + blockItem.arch$registryName().toString().replace(':', '-')),
				"", CraftingBookCategory.MISC, 1, 3, inputs, output);
	}
	
	@Override
	public Class<CompatTetheredLogRecipe> getRecipeClass() {
		return CompatTetheredLogRecipe.class;
	}

}
