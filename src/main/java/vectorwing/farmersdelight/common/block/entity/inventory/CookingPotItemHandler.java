package vectorwing.farmersdelight.common.block.entity.inventory;

import net.minecraft.core.Direction;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import vectorwing.farmersdelight.common.inventory.IItemHandler;

import javax.annotation.Nullable;

/**
 * Vue d'automatisation de la marmite : par le haut, les 6 ingrédients ; par les côtés et le bas,
 * le récipient en entrée et le repas en sortie.
 */
public class CookingPotItemHandler implements IItemHandler
{
	private static final int SLOTS_INPUT = 6;
	private static final int SLOT_CONTAINER_INPUT = 7;
	private static final int SLOT_MEAL_OUTPUT = 8;
	private final IItemHandler itemHandler;
	private final Direction side;

	public CookingPotItemHandler(IItemHandler itemHandler, @Nullable Direction side) {
		this.itemHandler = itemHandler;
		this.side = side;
	}

	private boolean top() {
		return side == null || side.equals(Direction.UP);
	}

	@Override
	public int size() {
		return itemHandler.size();
	}

	@Override
	public ItemResource getResource(int index) {
		return itemHandler.getResource(index);
	}

	@Override
	public long getAmountAsLong(int index) {
		return itemHandler.getAmountAsLong(index);
	}

	@Override
	public long getCapacityAsLong(int index, ItemResource resource) {
		return itemHandler.getCapacityAsLong(index, resource);
	}

	@Override
	public boolean isValid(int index, ItemResource resource) {
		return itemHandler.isValid(index, resource);
	}

	@Override
	public int insert(int index, ItemResource resource, int amount, TransactionContext transaction) {
		boolean allowed = top() ? index < SLOTS_INPUT : index == SLOT_CONTAINER_INPUT;
		return allowed ? itemHandler.insert(index, resource, amount, transaction) : 0;
	}

	@Override
	public int extract(int index, ItemResource resource, int amount, TransactionContext transaction) {
		boolean allowed = top() ? index < SLOTS_INPUT : index == SLOT_MEAL_OUTPUT;
		return allowed ? itemHandler.extract(index, resource, amount, transaction) : 0;
	}

	@Override
	public int getSlotLimit(int slot) {
		return itemHandler.getSlotLimit(slot);
	}
}
