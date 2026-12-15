package vectorwing.farmersdelight.common.inventory;

import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

/** Portage 26.3 : emplacement de menu adossé à un {@link IItemHandler}. */
public class SlotItemHandler extends ResourceHandlerSlot
{
	private final IItemHandler itemHandler;

	public SlotItemHandler(IItemHandler itemHandler, int index, int xPosition, int yPosition) {
		super(itemHandler, (i, resource, amount) -> {
			if (itemHandler instanceof ItemStackHandler handler) {
				handler.setStackInSlot(i, resource.toStack(amount));
			} else {
				throw new UnsupportedOperationException("Emplacement en lecture seule");
			}
		}, index, xPosition, yPosition);
		this.itemHandler = itemHandler;
	}

	public IItemHandler getItemHandler() {
		return itemHandler;
	}
}
