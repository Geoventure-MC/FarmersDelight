package vectorwing.farmersdelight.common.world;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import vectorwing.farmersdelight.FarmersDelight;

/**
 * Clés des parcelles de cultures sauvages. Portage 26.3 : les « configured features » deviennent des « features »
 * (worldgen/feature) ; leur contenu est dans les données (le générateur de données n'est pas porté).
 */
public class WildCropGeneration
{
	public static final ResourceKey<Feature> FEATURE_PATCH_SANDY_SHRUB = feature("patch_sandy_shrub");
	public static final ResourceKey<Feature> FEATURE_PATCH_WILD_CABBAGES = feature("patch_wild_cabbages");
	public static final ResourceKey<Feature> FEATURE_PATCH_WILD_ONIONS = feature("patch_wild_onions");
	public static final ResourceKey<Feature> FEATURE_PATCH_WILD_TOMATOES = feature("patch_wild_tomatoes");
	public static final ResourceKey<Feature> FEATURE_PATCH_WILD_CARROTS = feature("patch_wild_carrots");
	public static final ResourceKey<Feature> FEATURE_PATCH_WILD_POTATOES = feature("patch_wild_potatoes");
	public static final ResourceKey<Feature> FEATURE_PATCH_WILD_BEETROOTS = feature("patch_wild_beetroots");
	public static final ResourceKey<Feature> FEATURE_PATCH_WILD_RICE = feature("patch_wild_rice");
	public static final ResourceKey<Feature> FEATURE_PATCH_BROWN_MUSHROOM_COLONIES = feature("patch_brown_mushroom_colony");
	public static final ResourceKey<Feature> FEATURE_PATCH_RED_MUSHROOM_COLONIES = feature("patch_red_mushroom_colony");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_CABBAGES = placed("patch_wild_cabbages");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_ONIONS = placed("patch_wild_onions");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_TOMATOES = placed("patch_wild_tomatoes");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_CARROTS = placed("patch_wild_carrots");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_POTATOES = placed("patch_wild_potatoes");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_BEETROOTS = placed("patch_wild_beetroots");
	public static final ResourceKey<PlacedFeature> PATCH_WILD_RICE = placed("patch_wild_rice");
	public static final ResourceKey<PlacedFeature> PATCH_BROWN_MUSHROOM_COLONIES = placed("patch_brown_mushroom_colony");
	public static final ResourceKey<PlacedFeature> PATCH_RED_MUSHROOM_COLONIES = placed("patch_red_mushroom_colony");

	private static ResourceKey<Feature> feature(String name) {
		return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(FarmersDelight.MODID, name));
	}

	private static ResourceKey<PlacedFeature> placed(String name) {
		return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(FarmersDelight.MODID, name));
	}
}
