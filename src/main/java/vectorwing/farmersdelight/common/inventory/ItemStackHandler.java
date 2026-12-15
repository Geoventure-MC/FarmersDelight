package vectorwing.farmersdelight.common.inventory;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

/**
 * Portage 26.3 : remplaçant de l'ancien {@code ItemStackHandler} de NeoForge, bâti sur
 * {@link ItemStacksResourceHandler} (enregistrement par {@code serialize}/{@code deserialize}).
 * Les sous-classes surchargent {@link #getStackLimit}, {@link #isItemValid} et {@link #onContentsChanged(int)}
 * comme avant.
 */
public class ItemStackHandler extends ItemStacksResourceHandler implements IItemHandler
{
	public ItemStackHandler() {
		this(1);
	}

	public ItemStackHandler(int size) {
		super(size);
	}

	public ItemStackHandler(NonNullList<ItemStack> stacks) {
		super(stacks);
	}

	@Override
	public ItemStack getStackInSlot(int slot) {
		return stacks.get(slot);
	}

	/** Remplace le contenu sans contrôle, comme l'ancien {@code setStackInSlot}. */
	public void setStackInSlot(int slot, ItemStack stack) {
		ItemStack previous = stacks.get(slot);
		stacks.set(slot, stack);
		onContentsChanged(slot, previous);
	}

	public NonNullList<ItemStack> getStacks() {
		return stacks;
	}

	@Override
	public int getSlotLimit(int slot) {
		return 99;
	}

	protected int getStackLimit(int slot, ItemStack stack) {
		return Math.min(getSlotLimit(slot), stack.getMaxStackSize());
	}

	@Override
	protected int getCapacity(int index, ItemResource resource) {
		return resource.isEmpty() ? getSlotLimit(index) : getStackLimit(index, resource.toStack());
	}

	@Override
	public boolean isItemValid(int slot, ItemStack stack) {
		return true;
	}

	@Override
	public boolean isValid(int index, ItemResource resource) {
		return resource.isEmpty() || isItemValid(index, resource.toStack());
	}

	@Override
	protected final void onContentsChanged(int index, ItemStack previousContents) {
		onContentsChanged(index);
	}

	protected void onContentsChanged(int slot) {
	}
}
