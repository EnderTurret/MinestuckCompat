package net.enderturret.minestuckcompat;

import java.util.HashMap;
import java.util.Map;

import org.jetbrains.annotations.ApiStatus.Internal;

import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;

/**
 * Minestuck Compat's common config.
 * @author EnderTurret
 */
@Internal
public final class MinestuckCompatConfig {

	static final ModConfigSpec COMMON_SPEC;
	private static final MinestuckCompatConfig COMMON_INSTANCE;

	static {
		final var pair = new ModConfigSpec.Builder().configure(MinestuckCompatConfig::new);
		COMMON_SPEC = pair.getRight();
		COMMON_INSTANCE = pair.getLeft();
	}

	public final BooleanValue useExtraStuckInterpreters;
	public final BooleanValue enableDangerousGristCosts;
	public final BooleanValue dumpGristlessItems;
	public final BooleanValue dumpUnhandledRecipeTypes;
	public final BooleanValue dumpUnhandledRecipeTypesFiltering;
	public final BooleanValue checkConflictingCombinationRecipes;
	public final BooleanValue debugDefaultInterpreterRecipeEligibility;
	public final BooleanValue mysteriousConversionRecipes;

	/*
	public final BooleanValue shrinkGristSets;
	public final BooleanValue shortGristSets;
	public final BooleanValue internGristSets;
	*/

	private final Map<String, BooleanValue> enabledRecipes = new HashMap<>();

	private MinestuckCompatConfig(ModConfigSpec.Builder builder) {
		builder.comment("Settings related to grist costs.").push("grist");

		useExtraStuckInterpreters = builder.comment(
				"By default, when ExtraStuck is installed Minestuck Compat disables their interpreters in favor of its own.",
				"Turning this config option on will make Minestuck Compat disable its overlapping interpreters and allow",
				"ExtraStuck's interpreters to load."
				).define("useExtraStuckInterpreters", false);

		enableDangerousGristCosts = builder.comment(
				"In an effort to add grist costs for every obtainable item, Minestuck Compat adds some grist costs for some 'dangerous' items.",
				"These costs are disabled by default, but when enabled define costs for:",
				"- Action Claws",
				"- Allweddol",
				"- Magic Cueball",
				"- Vanilla items: Goat Horn, Heavy Core, Trial Key, Ominous Bottle, Ominous Trial Key"
				).define("enableDangerousGristCosts", false);

		dumpGristlessItems = builder.comment(
				"Whether or not to print a list of all items that lack grist costs to the log.",
				"This can be useful when building compatibility data packs.",
				"",
				"Unlike Minestuck's config option, this lists *all* items, not just those which are ingredients."
				).define("dumpGristlessItems", !FMLEnvironment.production);

		dumpUnhandledRecipeTypes = builder.comment(
				"Whether or not to print a list of all recipe types that lack interpreters to the log.",
				"This can be useful when building compatibility data packs."
				).define("dumpUnhandledRecipeTypes", false);

		dumpUnhandledRecipeTypesFiltering = builder.comment(
				"Whether or not to filter some (intentionally unsupported) recipe types out of the recipe type dump.",
				"Certain recipe types, like Mekanism's chemical-only recipe types, will always be filtered out,",
				"as they cannot realistically be supported due to limitations of Minestuck's grist cost system."
				).define("dumpUnhandledRecipeTypesFiltering", true);

		debugDefaultInterpreterRecipeEligibility = builder.comment(
				"Whether or not to print information about unhandled recipes that go through the 'minestuck:default'",
				"interpreter.",
				"",
				"These usually indicate recipe serializers that need special handling.",
				"For example because they report that they're special (i.e., hidden from the recipe book),",
				"or because they report no ingredients or results via the vanilla codepath (which means the",
				"recipe's internal representation may be considerably more advanced or abstracted).",
				"",
				"For the former (isSpecial() == true), see Create's recipes as an example.",
				"For the latter (ingredients and results are empty), see Mekanism's recipes as an example.",
				"",
				"In the case that the recipe is \"special\" but otherwise eligible, Minestuck Compat provides",
				"the \"minestuckcompat:simple\" interpreter, which can be instructed to allow \"special\"",
				"recipes by adding `\"ignore_simple\": false` to its definition. The interpreter is otherwise",
				"a one-to-one clone of Minestuck's default interpreter (besides allowing an added cost)."
				).define("debugDefaultInterpreterRecipeEligibility", false);

		builder.comment("Settings for turning on/off grist cost integration for supported mods.").push("integration");

		defineEnabledRecipes(builder, "ae2", "Applied Energistics 2");
		defineEnabledRecipes(builder, "biomesoplenty", "Biomes O' Plenty");
		defineEnabledRecipes(builder, "create", "Create");
		defineEnabledRecipes(builder, "extradelight", "ExtraDelight");
		defineEnabledRecipes(builder, "farmersdelight", "Farmer's Delight");
		defineEnabledRecipes(builder, "immersiveengineering", "Immersive Engineering");
		defineEnabledRecipes(builder, "mekanism", "Mekanism");
		defineEnabledRecipes(builder, "minestuck", "Minestuck");
		defineEnabledRecipes(builder, "minecraft", "Minecraft");
		defineEnabledRecipes(builder, "quark", "Quark");

		defineEnabledRecipes(builder, "appmek", "Applied Mekanistics");
		defineEnabledRecipes(builder, "buildersaddition2", "Builders Crafts & Additions 2");
		defineEnabledRecipes(builder, "createoreexcavation", "Create Ore Excavation");
		defineEnabledRecipes(builder, "dankstorage", "Dank Storage");
		defineEnabledRecipes(builder, "expandedstorage", "Expanded Storage");
		defineEnabledRecipes(builder, "framedblocks", "FramedBlocks");
		defineEnabledRecipes(builder, "gravestone", "GraveStone Mod");
		//defineEnabledRecipes(builder, "gtceu", "GregTech CEu");
		defineEnabledRecipes(builder, "hostilenetworks", "Hostile Neural Networks");
		defineEnabledRecipes(builder, "lootr", "Lootr");
		defineEnabledRecipes(builder, "lunarnether", "Lunar Nether");
		defineEnabledRecipes(builder, "supplementaries", "Supplementaries");

		builder.pop(2);

		checkConflictingCombinationRecipes = builder.comment(
				"Whether or not to check for overlapping punch designix and totem lathe (combination) recipes."
				).define("checkConflictingCombinationRecipes", false);

		mysteriousConversionRecipes = builder.comment(
				"Whether or not to add \"Mysterious Conversions\" for Minestuck's transforming weapons to JEI when Create is installed.",
				"Mods and resource packs can add their own such weapons by adding a mymod:minestuckcompat/swapping_weapons.json file."
				).define("mysteriousConversionRecipes", true);

		/*
		builder.comment("Settings related to Minestuck Compat's optimizations.").push("performance");

		shrinkGristSets = builder.comment(
				"Whether or not to use vastly more efficient GristSet implementations to reduce memory usage."
				).define("shrinkGristSets", true);
		shortGristSets = builder.comment(
				"Whether or not to use an even smaller GristSet implementation where applicable."
				).define("shortGristSets", true);
		internGristSets = builder.comment(
				"Whether or not to intern (deduplicate) GristSets."
				).define("internGristSets", true);
		*/
	}

	private void defineEnabledRecipes(ModConfigSpec.Builder builder, String modId, String name) {
		enabledRecipes.put(modId, builder
				.comment("Whether or not to enable Minestuck Compat's grist cost and combination recipes for " + name + ".")
				.define(name, true));
	}

	public boolean isModEnabled(String modId) {
		final BooleanValue val = enabledRecipes.get(modId);
		if (val == null) {
			MinestuckCompat.LOGGER.warn("Unknown mod ID {} in config query", modId);
			return false;
		}

		return val.getAsBoolean();
	}

	public static MinestuckCompatConfig common() {
		return COMMON_INSTANCE;
	}
}