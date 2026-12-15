package vectorwing.farmersdelight.common.world.feature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Optional;

/**
 * Parcelle de cultures sauvages : sol (facultatif), culture principale, plantes secondaires.
 * Portage 26.3 : une « feature » est un enregistrement de données (l'ancienne configuration en fait partie).
 */
public record WildCropFeature(int tries, int xzSpread, int ySpread, Holder<PlacedFeature> primaryFeature,
							  Holder<PlacedFeature> secondaryFeature, Optional<Holder<PlacedFeature>> floorFeature) implements Feature
{
	public static final MapCodec<WildCropFeature> CODEC = RecordCodecBuilder.mapCodec(config -> config.group(
		ExtraCodecs.POSITIVE_INT.fieldOf("tries").orElse(64).forGetter(WildCropFeature::tries),
		ExtraCodecs.NON_NEGATIVE_INT.fieldOf("xz_spread").orElse(4).forGetter(WildCropFeature::xzSpread),
		ExtraCodecs.NON_NEGATIVE_INT.fieldOf("y_spread").orElse(3).forGetter(WildCropFeature::ySpread),
		PlacedFeature.CODEC.fieldOf("primary_feature").forGetter(WildCropFeature::primaryFeature),
		PlacedFeature.CODEC.fieldOf("secondary_feature").forGetter(WildCropFeature::secondaryFeature),
		PlacedFeature.CODEC.optionalFieldOf("floor_feature").forGetter(WildCropFeature::floorFeature)
	).apply(config, WildCropFeature::new));


	@Override
	public MapCodec<WildCropFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		int i = 0;
		int xz = xzSpread + 1;
		int y = ySpread + 1;
		BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();

		if (floorFeature.isPresent()) {
			for (int j = 0; j < tries; ++j) {
				mutablePos.setWithOffset(origin, random.nextInt(xz) - random.nextInt(xz), random.nextInt(y) - random.nextInt(y), random.nextInt(xz) - random.nextInt(xz));
				if (floorFeature.get().value().place(level, chunkGenerator, random, mutablePos)) {
					++i;
				}
			}
		}

		for (int k = 0; k < tries; ++k) {
			int shorterXZ = Math.max(1, xz - 2);
			mutablePos.setWithOffset(origin, random.nextInt(shorterXZ) - random.nextInt(shorterXZ), random.nextInt(y) - random.nextInt(y), random.nextInt(shorterXZ) - random.nextInt(shorterXZ));
			if (primaryFeature.value().place(level, chunkGenerator, random, mutablePos)) {
				++i;
			}
		}

		for (int l = 0; l < tries; ++l) {
			mutablePos.setWithOffset(origin, random.nextInt(xz) - random.nextInt(xz), random.nextInt(y) - random.nextInt(y), random.nextInt(xz) - random.nextInt(xz));
			if (secondaryFeature.value().place(level, chunkGenerator, random, mutablePos)) {
				++i;
			}
		}

		return i > 0;
	}
}
