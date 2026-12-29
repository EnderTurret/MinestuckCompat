package net.enderturret.minestuckcompat.mixin.feature.grist_source_conditions;

import java.util.List;
import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mraof.minestuck.alchemy.recipe.generator.recipe.RecipeGeneratedCostHandler;
import com.mraof.minestuck.alchemy.recipe.generator.recipe.RecipeGeneratedCostHandler.SourceEntry;

import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;

import net.neoforged.neoforge.common.conditions.WithConditions;

import net.enderturret.minestuckcompat.MinestuckCompatConfig;
import net.enderturret.minestuckcompat.alchemy.MixinHooks;

@Mixin(RecipeGeneratedCostHandler.class)
public abstract class MixinRecipeGeneratedCostHandler extends SimplePreparableReloadListener<List<RecipeGeneratedCostHandler.SourceEntry>> {

	@ModifyExpressionValue(at = @At(value = "INVOKE", target = "Ljava/util/Optional;isPresent()Z"), method = "prepare")
	private static boolean minestuckcompat$useConditionalSources(boolean original,
			@Local(name = "resourceOptional", ordinal = 0, index = 7) Optional<Resource> resourceOptional,
			@Local(name = "optional", ordinal = 2, index = 12) Optional<WithConditions<SourceEntry>> optional) {
		if (!original) return original;

		final boolean isExtraStuck = !MinestuckCompatConfig.common().useExtraStuckInterpreters.getAsBoolean()
				&& resourceOptional.get().sourcePackId().contains("extrastuck")
				&& MixinHooks.isExcludedExtraStuckInterpreter(optional.get().carrier());

		return !isExtraStuck;
	}
}