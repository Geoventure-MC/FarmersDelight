package vectorwing.farmersdelight.common.registry;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.world.feature.WildCropFeature;
import vectorwing.farmersdelight.common.world.feature.WildRiceFeature;

import java.util.function.Supplier;

/** Types de « features » (26.3 : registre worldgen/feature_type de codecs). */
public class ModBiomeFeatures
{
	public static final DeferredRegister<MapCodec<? extends Feature>> FEATURES = DeferredRegister.create(Registries.FEATURE_TYPE, FarmersDelight.MODID);

	public static final Supplier<MapCodec<WildRiceFeature>> WILD_RICE = FEATURES.register("wild_rice", () -> WildRiceFeature.CODEC);
	public static final Supplier<MapCodec<WildCropFeature>> WILD_CROP = FEATURES.register("wild_crop", () -> WildCropFeature.CODEC);
}
