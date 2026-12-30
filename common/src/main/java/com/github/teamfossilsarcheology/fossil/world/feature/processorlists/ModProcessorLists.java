package com.github.teamfossilsarcheology.fossil.world.feature.processorlists;

import java.util.List;

import com.github.teamfossilsarcheology.fossil.FossilMod;
import com.google.common.collect.ImmutableList;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.AlwaysTrueTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.ProcessorRule;
import net.minecraft.world.level.levelgen.structure.templatesystem.RandomBlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

public class ModProcessorLists {
	public static final ResourceKey<StructureProcessorList> ACADEMY_PROCESSOR = createKey("egyptian_academy");

	public static void bootstrap(BootstapContext<StructureProcessorList> context) {
		register(context, ACADEMY_PROCESSOR,

				ImmutableList.of(new RuleProcessor(ImmutableList.of(
						// List of rules
						//new ProcessorRule(new RandomBlockMatchTest(Blocks.AIR, 0.01F), AlwaysTrueTest.INSTANCE,
						//		Blocks.COBWEB.defaultBlockState()),
						//new ProcessorRule(new RandomBlockMatchTest(Blocks.SANDSTONE, 0.02F), AlwaysTrueTest.INSTANCE,
						//		Blocks.SMOOTH_SANDSTONE.defaultBlockState()),
						//new ProcessorRule(new RandomBlockMatchTest(Blocks.SMOOTH_SANDSTONE, 0.05F), AlwaysTrueTest.INSTANCE,
						//		Blocks.SANDSTONE.defaultBlockState()),
						//new ProcessorRule(new RandomBlockMatchTest(Blocks.AIR, 0.005F), AlwaysTrueTest.INSTANCE,
						//		Blocks.SAND.defaultBlockState())
				//
				))));
	}

	private static ResourceKey<StructureProcessorList> createKey(String name) {
		return ResourceKey.create(Registries.PROCESSOR_LIST, FossilMod.location(name));

	}

	private static void register(BootstapContext<StructureProcessorList> context,
			ResourceKey<StructureProcessorList> key, List<StructureProcessor> processors) {
		context.register(key, new StructureProcessorList(processors));
	}
}
