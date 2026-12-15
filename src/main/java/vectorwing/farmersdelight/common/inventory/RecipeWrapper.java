package vectorwing.farmersdelight.common.inventory;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

/** Portage 26.3 : entrée de recette lue dans un {@link IItemHandler}. */
public class RecipeWrapper implements RecipeInput
{
	protected final IItemHandler inv;

	public RecipeWrapper(IItemHandler inv) {
		this.inv = inv;
	}

	@Override
	public ItemStack getItem(int slot) {
		return inv.getStackInSlot(slot);
	}

	@Override
	public int size() {
		return inv.getSlots();
	}
}
