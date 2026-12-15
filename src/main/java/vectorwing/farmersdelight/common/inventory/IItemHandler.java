package vectorwing.farmersdelight.common.inventory;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * Portage 26.3 : l'ancienne interface d'inventaire (supprimée de NeoForge), réécrite au-dessus de
 * {@link ResourceHandler}. Les autres mods voient un gestionnaire NeoForge natif ; le code de
 * Farmer's Delight garde ses appels {@code getStackInSlot} / {@code insertItem} / {@code extractItem}.
 */
public interface IItemHandler extends ResourceHandler<ItemResource>
{
	default int getSlots() {
		return size();
	}

	default ItemStack getStackInSlot(int slot) {
		return ItemUtil.getStack(this, slot);
	}

	default ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
		return ItemUtil.insertItemReturnRemaining(this, slot, stack, simulate, null);
	}

	default ItemStack extractItem(int slot, int amount, boolean simulate) {
		ItemResource resource = getResource(slot);
		if (resource.isEmpty() || amount <= 0) {
			return ItemStack.EMPTY;
		}
		try (Transaction tx = Transaction.openRoot()) {
			int extracted = extract(slot, resource, amount, tx);
			if (!simulate) {
				tx.commit();
			}
			return extracted == 0 ? ItemStack.EMPTY : resource.toStack(extracted);
		}
	}

	default int getSlotLimit(int slot) {
		return 99;
	}

	default boolean isItemValid(int slot, ItemStack stack) {
		return stack.isEmpty() || isValid(slot, ItemResource.of(stack));
	}
}
