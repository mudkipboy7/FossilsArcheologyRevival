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

	public static boolean isValid(ItemStack stack) {
		if (stack.getItem() instanceof BlockItem blockItem) {
			String nameSpace = stack.getItem().arch$registryName().getNamespace();
			return ALLOW_ANY || (stack.is(ItemTags.LOGS) && nameSpace != "minecraft" && nameSpace != "fossil");

		}
		return false;
	}
}
