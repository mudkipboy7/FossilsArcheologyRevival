package com.github.teamfossilsarcheology.fossil.recipe;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.github.teamfossilsarcheology.fossil.item.ToyScratchingPostItem;
import com.github.teamfossilsarcheology.fossil.item.ToyTetheredLogItem;

import me.shedaniel.rei.plugin.common.displays.crafting.DefaultShapedDisplay;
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
import net.minecraft.world.level.block.SlabBlock;

public class CompatTetheredLogRecipe extends CustomRecipe {
	private static final boolean ALLOW_ANY = false;

	public CompatTetheredLogRecipe(ResourceLocation id, CraftingBookCategory category) {
		super(id, category);
	}

	@Override
	public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
		for (int i = 6; i < 9; i++) {
			ItemStack ingredient = container.getItem(i);
			if (isValid(ingredient))
				return ToyTetheredLogItem.CompatTetheredLog.getOfType(((BlockItem) ingredient.getItem()).getBlock());
		}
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
		 * mud- There is definitely a better way to do this but I'm very stupid.
		 */
		for (int i = 0; i < 3; i++) {
			ItemStack string1 = container.getItem(i);
			ItemStack string2 = container.getItem(i + 3);
			ItemStack log = container.getItem(i + 6);
			if (string1.is(Items.STRING) && string2.is(Items.STRING) && isValid(log)) {
				for (int j = 0; j < 9; j++) {
					if (!container.getItem(j).isEmpty() && j != i && j != i + 3 && j != i + 6)
						return false;

				}
				return true;
			}
		}
		return false;
	}

	private static boolean isValid(ItemStack stack) {
		if (stack.getItem() instanceof BlockItem blockItem) {
			String nameSpace = stack.getItem().arch$registryName().getNamespace();
			String ID = stack.getItem().arch$registryName().getPath();
			/*
			 * This filters out anything that is not a log, anything thats from vanilla or
			 * this mod, and anything thats a stripped log or wood (all sides bark)
			 */
			return ALLOW_ANY || (stack.is(ItemTags.LOGS) && nameSpace != "minecraft" && nameSpace != "fossil"
					&& !ID.contains("stripped") && !ID.contains("wood"));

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
			toys.add(ToyTetheredLogItem.CompatTetheredLog.getOfType(blockItem.getBlock()));
		}
		return toys;
	}

	public static ShapedRecipe getJEIREIRecipe(BlockItem blockItem) {
		ItemStack output = ToyTetheredLogItem.CompatTetheredLog.getOfType(blockItem.getBlock());
		NonNullList<Ingredient> inputs = NonNullList.of(Ingredient.EMPTY, Ingredient.of(Items.STRING),
				Ingredient.of(Items.STRING), Ingredient.of(blockItem));
		return new ShapedRecipe(
				FossilMod.location("compat_tethered_log_" + blockItem.arch$registryName().toString().replace(':', '-')),
				"", CraftingBookCategory.MISC, 1, 3, inputs, output);
	}
}
