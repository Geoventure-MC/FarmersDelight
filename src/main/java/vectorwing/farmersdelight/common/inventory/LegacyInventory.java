package vectorwing.farmersdelight.common.inventory;

import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.SharedConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.util.datafix.DataFixers;
import net.minecraft.util.datafix.fixes.References;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Portage 26.3 : lecture et écriture des inventaires de Farmer's Delight au format d'avant
 * ({@code {Items: [{Slot, ...pile}], Size}}), pour relire les mondes existants.
 *
 * <p>Une pile écrite par Minecraft 1.20.1 (clé {@code Count}, NBT dans {@code tag}) n'est pas convertie par
 * Minecraft, qui ne sait pas que ce bloc-entité contient des objets : elle passe ici par le correcteur de données
 * vanilla, depuis la version de données de la 1.20.1. Les piles 1.21.x et 26.x sont lues directement.
 */
public final class LegacyInventory
{
	/** Version de données de Minecraft 1.20.1. */
	public static final int DATA_VERSION_1_20_1 = 3465;

	private LegacyInventory() {
	}

	private static DynamicOps<Tag> ops(HolderLookup.Provider lookup) {
		return lookup.createSerializationContext(NbtOps.INSTANCE);
	}

	/** Une pile, convertie depuis la 1.20.1 si elle en a le format. Pile vide si illisible. */
	public static ItemStack parseStack(HolderLookup.Provider lookup, CompoundTag tag) {
		if (tag == null || tag.isEmpty()) {
			return ItemStack.EMPTY;
		}
		CompoundTag t = tag;
		if (t.contains("Count") && !t.contains("count")) {
			int to = SharedConstants.getCurrentVersion().dataVersion().version();
			Tag fixed = DataFixers.getDataFixer().update(References.ITEM_STACK,
				new Dynamic<>(NbtOps.INSTANCE, (Tag) t), DATA_VERSION_1_20_1, to).getValue();
			if (fixed instanceof CompoundTag c) {
				t = c;
			}
		}
		return ItemStack.OPTIONAL_CODEC.parse(ops(lookup), t).result().orElse(ItemStack.EMPTY);
	}

	/** Pile seule rangée sous {@code key}. */
	public static ItemStack readStack(ValueInput input, String key) {
		return input.read(key, CompoundTag.CODEC).map(t -> parseStack(input.lookup(), t)).orElse(ItemStack.EMPTY);
	}

	public static void writeStack(ValueOutput output, String key, ItemStack stack) {
		if (!stack.isEmpty()) {
			output.store(key, ItemStack.CODEC, stack);
		}
	}

	/** Remplit {@code handler} depuis l'inventaire rangé sous {@code key} (emplacements absents : vidés). */
	public static void load(ValueInput input, String key, ItemStackHandler handler) {
		input.read(key, CompoundTag.CODEC).ifPresent(tag -> load(input.lookup(), tag, handler));
	}

	/**
	 * Comme {@link #load(ValueInput, String, ItemStackHandler)}, mais accepte aussi une liste {@code Items} rangée à la
	 * racine (ancien format du fourneau de Farmer's Delight).
	 */
	public static void loadOrRoot(ValueInput input, String key, ItemStackHandler handler) {
		java.util.Optional<CompoundTag> tag = input.read(key, CompoundTag.CODEC);
		if (tag.isPresent()) {
			load(input.lookup(), tag.get(), handler);
			return;
		}
		input.read("Items", net.minecraft.util.ExtraCodecs.NBT).filter(t -> t instanceof ListTag).ifPresent(items -> {
			CompoundTag root = new CompoundTag();
			root.put("Items", items);
			load(input.lookup(), root, handler);
		});
	}

	/** Étiquette de mise à jour (client) écrite par {@code writer}. */
	public static CompoundTag updateTag(HolderLookup.Provider registries, java.util.function.Consumer<ValueOutput> writer) {
		net.minecraft.world.level.storage.TagValueOutput output =
			net.minecraft.world.level.storage.TagValueOutput.createWithContext(net.minecraft.util.ProblemReporter.DISCARDING, registries);
		writer.accept(output);
		return output.buildResult();
	}

	public static void load(HolderLookup.Provider lookup, CompoundTag tag, ItemStackHandler handler) {
		for (int i = 0; i < handler.getSlots(); i++) {
			handler.getStacks().set(i, ItemStack.EMPTY);
		}
		if (!(tag.get("Items") instanceof ListTag items)) {
			return;
		}
		for (Tag element : items) {
			if (element instanceof CompoundTag item) {
				int slot = item.getIntOr("Slot", -1);
				if (slot >= 0 && slot < handler.getSlots()) {
					handler.getStacks().set(slot, parseStack(lookup, item));
				}
			}
		}
	}

	/** Range {@code handler} sous {@code key}, au format {@code {Items: [{Slot, ...pile}], Size}}. */
	public static void save(ValueOutput output, String key, ItemStackHandler handler) {
		ValueOutput inventory = output.child(key);
		ValueOutput.ValueOutputList items = inventory.childrenList("Items");
		for (int i = 0; i < handler.getSlots(); i++) {
			ItemStack stack = handler.getStackInSlot(i);
			if (!stack.isEmpty()) {
				ValueOutput item = items.addChild();
				item.putInt("Slot", i);
				item.store(ItemStack.MAP_CODEC, stack);
			}
		}
		inventory.putInt("Size", handler.getSlots());
	}
}
