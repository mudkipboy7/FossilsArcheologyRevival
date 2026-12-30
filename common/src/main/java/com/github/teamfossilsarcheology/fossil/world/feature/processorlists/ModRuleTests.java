package com.github.teamfossilsarcheology.fossil.world.feature.processorlists;

import com.github.teamfossilsarcheology.fossil.FossilMod;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTestType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

public class ModRuleTests {
	public static final ResourceKey<RuleTestType<?>> GROUNDED_RANDOM_BLOCK = createKey("egyptian_academy");

	public static void bootstrap(BootstapContext<RuleTestType<?>> context) {
		
	}

	private static ResourceKey<RuleTestType<?>> createKey(String name) {
		return ResourceKey.create(Registries.RULE_TEST, FossilMod.location(name));

	}
}
