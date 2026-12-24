package com.github.teamfossilsarcheology.fossil.compat.jei;

import java.util.ArrayList;
import java.util.List;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;
import com.github.teamfossilsarcheology.fossil.item.ToyTetheredLogItem;
import com.github.teamfossilsarcheology.fossil.recipe.CompatScratchingPostRecipe;
import com.github.teamfossilsarcheology.fossil.recipe.CompatTetheredLogRecipe;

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

public class CompatTetheredLogJEI implements IIngredientSubtypeInterpreter<ItemStack> {
	public static final CompatTetheredLogJEI INSTANCE = new CompatTetheredLogJEI();

	@Override
	public String apply(ItemStack ingredient, UidContext context) {
		return ToyTetheredLogItem.CompatTetheredLog.getTypeOf(ingredient).arch$registryName().toString();
	}

	public static List<CraftingRecipe> createRecipes(IStackHelper stackHelper) {
		List<CraftingRecipe> list = new ArrayList<>();
		BuiltInRegistries.ITEM.forEach(x -> {
			Item item = x;
			if (CompatTetheredLogRecipe.isValid(item.getDefaultInstance())) {
				list.add(makeRecipe((BlockItem) item));
			}
		});
		return list;

	}

	private static CraftingRecipe makeRecipe(BlockItem block) {
		ItemStack output = ToyTetheredLogItem.CompatTetheredLog.getOfType(block.getBlock());
		NonNullList<Ingredient> inputs = NonNullList.of(Ingredient.EMPTY, Ingredient.of(Items.STRING),
				Ingredient.of(Items.STRING), Ingredient.of(block));
		return new ShapedRecipe(
				FossilMod.location("compat_tethered_log_" + block.arch$registryName().toString().replace(':', '-')),
				NONE, CraftingBookCategory.MISC, 1, 3, inputs, output);

	}
}
