package vectorwing.farmersdelight.common.crafting.ingredient;

import org.jspecify.annotations.Nullable;
import net.minecraft.world.item.ItemStackTemplate;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.common.Configuration;

/**
 * Credits to the Create team for the implementation of results with chances!
 */
public record ChanceResult(@Nullable ItemStackTemplate result, float chance)
{
	// Portage 26.3 : le résultat est un ItemStackTemplate (une ItemStack ne peut pas être créée pendant l'amorçage des données).
	public static final ChanceResult EMPTY = new ChanceResult(null, 1);
	public static final Codec<ChanceResult> CODEC = RecordCodecBuilder.create(inst -> inst.group(
			ItemStackTemplate.CODEC.fieldOf("item").forGetter(ChanceResult::result),
			Codec.FLOAT.optionalFieldOf("chance", 1.0f).forGetter(ChanceResult::chance)
	).apply(inst, ChanceResult::new));

	public ItemStack stack() {
		return result == null ? ItemStack.EMPTY : result.create();
	}

	public ItemStack rollOutput(RandomSource random, int fortuneLevel) {
		ItemStack stack = stack();
		int outputAmount = stack.getCount();
		double fortuneBonus = Configuration.CUTTING_BOARD_FORTUNE_BONUS.get() * fortuneLevel;
		for (int roll = 0; roll < stack.getCount(); roll++)
			if (random.nextFloat() > chance + fortuneBonus)
				outputAmount--;
		if (outputAmount == 0)
			return ItemStack.EMPTY;
		stack.setCount(outputAmount);
		return stack;
	}

	public void write(RegistryFriendlyByteBuf buffer) {
		ItemStackTemplate.STREAM_CODEC.encode(buffer, java.util.Objects.requireNonNull(result));
		buffer.writeFloat(chance());
	}

	public static ChanceResult read(RegistryFriendlyByteBuf buffer) {
		return new ChanceResult(ItemStackTemplate.STREAM_CODEC.decode(buffer), buffer.readFloat());
	}
}
