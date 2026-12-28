package net.enderturret.minestuckcompat.data.recipe;

import static com.mraof.minestuck.api.alchemy.GristTypes.*;
import static net.minecraft.world.item.Items.*;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.ApiStatus.Internal;

import com.mraof.minestuck.api.alchemy.GristTypes;
import com.mraof.minestuck.item.MSItems;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

import net.neoforged.neoforge.common.Tags;

import net.enderturret.minestuckcompat.ConfigCondition;
import net.enderturret.minestuckcompat.MinestuckCompat;
import net.enderturret.minestuckcompat.data.util.AbstractRecipeProvider;
import net.enderturret.minestuckcompat.data.util.RenamingRecipeOutput;

@Internal
public final class VanillaRecipes extends AbstractRecipeProvider {

	public VanillaRecipes(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput _recipeOutput) {
		final RecipeOutput output = new RenamingRecipeOutput(_recipeOutput, MinestuckCompat.MOD_ID, "vanilla")
				.withConditions(new ConfigCondition("minecraft"));
		final RecipeOutput dangerous = output.withConditions(new ConfigCondition("enableDangerousGristCosts", ""));

		// Minestuck doesn't seem to understand smithing recipes, despite having an interpreter for them.
		// I suspect it's some kind of circular dependency from the smithing template.
		sourceGristCost(NETHERITE_AXE).source(DIAMOND_AXE).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_HOE).source(DIAMOND_HOE).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_PICKAXE).source(DIAMOND_PICKAXE).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_SHOVEL).source(DIAMOND_SHOVEL).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_SWORD).source(DIAMOND_SWORD).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_HELMET).source(DIAMOND_HELMET).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_CHESTPLATE).source(DIAMOND_CHESTPLATE).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_LEGGINGS).source(DIAMOND_LEGGINGS).source(NETHERITE_INGOT).build(output);
		sourceGristCost(NETHERITE_BOOTS).source(DIAMOND_BOOTS).source(NETHERITE_INGOT).build(output);

		gristCost(GOAT_HORN).grist(CAULK, 5).grist(MERCURY, 10).build(dangerous);
		gristCost(HEAVY_CORE).grist(BUILD, 96).grist(RUST, 144).build(dangerous);
		gristCost(TRIAL_KEY).grist(SHALE, 9).grist(TAR, 48).build(dangerous);
		sourceGristCost(OMINOUS_BOTTLE).grist(TAR, 16).source(GLASS_BOTTLE).build(dangerous);
		sourceGristCost(OMINOUS_TRIAL_KEY).source(OMINOUS_BOTTLE).source(TRIAL_KEY).build(dangerous);

		// Balm adds some of these to the c:stones tag, which gives them explicit grist costs.
		gristCost(INFESTED_STONE).grist(BUILD, 2).build(output.withConditions(not(modLoaded("balm"))));
		gristCost(INFESTED_STONE_BRICKS).grist(BUILD, 2).build(output);
		gristCost(INFESTED_MOSSY_STONE_BRICKS).grist(BUILD, 2).grist(MARBLE, 1).build(output);
		gristCost(INFESTED_CRACKED_STONE_BRICKS).grist(BUILD, 2).build(output);
		gristCost(INFESTED_CHISELED_STONE_BRICKS).grist(BUILD, 2).build(output);
		gristCost(INFESTED_DEEPSLATE).grist(BUILD, 2).build(output.withConditions(not(modLoaded("balm"))));

		//
		// Combination Recipes
		//

		// Trims

		combination(SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(COBBLESTONE).input(TRIPWIRE_HOOK).build(output);
		combination(VEX_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(COBBLESTONE).input(TOTEM_OF_UNDYING).build(output);
		combination(WILD_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(MOSSY_COBBLESTONE).input(MANGROVE_PROPAGULE).build(output);
		combination(COAST_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(COBBLESTONE).input(WATER_BUCKET).build(output);
		combination(DUNE_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(SANDSTONE).input(SAND).build(output);
		combination(WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(TERRACOTTA).input(LEATHER_BOOTS).build(output);
		combination(RAISER_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(TERRACOTTA).input(CARROT).build(output);
		combination(SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(TERRACOTTA).input(CRAFTING_TABLE).build(output);
		// I have absolutely no idea what to do with this one.
		combination(HOST_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(TERRACOTTA).input(ItemTags.SIGNS).build(output);
		combination(WARD_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(COBBLED_DEEPSLATE).input(SCULK_CATALYST).build(output);
		combination(SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(COBBLED_DEEPSLATE).input(SCULK_SENSOR).build(output);
		combination(TIDE_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(PRISMARINE).input(HEART_OF_THE_SEA).build(output);
		combination(SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(BLACKSTONE).input(PIGLIN_BANNER_PATTERN).build(output);
		combination(RIB_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(NETHERRACK).input(WITHER_SKELETON_SKULL).build(output);
		combination(EYE_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(END_STONE).input(ENDER_EYE).build(output);
		combination(SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(PURPUR_BLOCK).input(END_ROD).build(output);
		combination(FLOW_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(BREEZE_ROD).input(WIND_CHARGE).build(output);
		combination(BOLT_ARMOR_TRIM_SMITHING_TEMPLATE).or().input(COPPER_BLOCK).input(LIGHTNING_ROD).build(output);

		// Miscellaneous

		combination(SNIFFER_EGG).or().input(EGG).input(CLOCK).build(output);
		combination(TURTLE_EGG).or().input(EGG).input(WATER_BUCKET).build(output);

		combination(NETHERITE_UPGRADE_SMITHING_TEMPLATE).or().input(Items.NETHERITE_INGOT).input(Items.DIAMOND).build(output);
		combination(OMINOUS_TRIAL_KEY).or().input(TRIAL_KEY).input(OMINOUS_BOTTLE).build(output);
		combination(OMINOUS_BOTTLE).or().input(Items.GLASS_BOTTLE).input(Items.CROSSBOW).build(output);
		combination(TRIAL_KEY).or().input(Items.COPPER_INGOT).input(Items.WITHER_SKELETON_SKULL).build(output);
		combination(HEAVY_CORE).and().input(MSItems.PLUTONIUM_CORE).input(ANVIL).build(output);

		//
		// Combinations for Minecraft content that's effectively unobtainable if you start in the Medium.
		//

		combination(TOTEM_OF_UNDYING).or().input(PLAYER_HEAD).input(MSItems.TILLDEATH_HANDBOOK).build(output);
		combination(SUSPICIOUS_GRAVEL).and().input(MSItems.SUSHROOM).input(GRAVEL).build(output);
		combination(SUSPICIOUS_SAND).and().input(MSItems.SUSHROOM).input(SAND).build(output);
		combination(NETHER_STAR).and().input(WITHER_SKELETON_SKULL).input(FIREWORK_STAR).build(output);

		combination(INFESTED_COBBLESTONE).and().input(MSItems.SUSHROOM).input(COBBLESTONE).build(output);
		combination(INFESTED_STONE).and().input(MSItems.SUSHROOM).input(STONE).build(output);
		combination(INFESTED_STONE_BRICKS).and().input(MSItems.SUSHROOM).input(STONE_BRICKS).build(output);
		combination(INFESTED_MOSSY_STONE_BRICKS).and().input(MSItems.SUSHROOM).input(MOSSY_STONE_BRICKS).build(output);
		combination(INFESTED_CRACKED_STONE_BRICKS).and().input(MSItems.SUSHROOM).input(CRACKED_STONE_BRICKS).build(output);
		combination(INFESTED_CHISELED_STONE_BRICKS).and().input(MSItems.SUSHROOM).input(CHISELED_STONE_BRICKS).build(output);
		combination(INFESTED_DEEPSLATE).and().input(MSItems.SUSHROOM).input(DEEPSLATE).build(output);

		// These are replacements for Minestuck's existing recipes so they don't conflict with the dust recipes in MekanismRecipes.
		combination(CLOCK).or().input(REDSTONE).input(GOLD_INGOT).build(output);
		combination(LIGHTNING_ROD).or().input(REDSTONE).input(COPPER_INGOT).build(output);
	}
}