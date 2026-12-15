package vectorwing.farmersdelight.client.gui;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.ARGB;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import vectorwing.farmersdelight.common.utility.TextUtils;

/** Infobulle de la marmite (plat contenu). Portage 26.3 : extractText / extractImage. */
public class CookingPotTooltip implements ClientTooltipComponent
{
	private static final int ITEM_SIZE = 16;
	private static final int MARGIN = 4;

	private final ItemStack mealStack;

	public CookingPotTooltip(CookingPotTooltipComponent tooltip) {
		this.mealStack = tooltip.mealStack;
	}

	private static int spacing(Font font) {
		return font.lineHeight + 1;
	}

	private MutableComponent servings() {
		return mealStack.getCount() == 1
				? TextUtils.tooltip("cooking_pot.single_serving")
				: TextUtils.tooltip("cooking_pot.many_servings", mealStack.getCount());
	}

	@Override
	public int getHeight(Font font) {
		return mealStack.isEmpty() ? spacing(font) : spacing(font) + ITEM_SIZE;
	}

	@Override
	public int getWidth(Font font) {
		if (!mealStack.isEmpty()) {
			return Math.max(font.width(servings()), font.width(mealStack.getHoverName()) + 20);
		}
		return font.width(TextUtils.tooltip("cooking_pot.empty"));
	}

	@Override
	public void extractImage(Font font, int x, int y, int w, int h, GuiGraphicsExtractor graphics) {
		if (mealStack.isEmpty()) return;
		graphics.item(mealStack, x, y + spacing(font));
	}

	@Override
	public void extractText(GuiGraphicsExtractor graphics, Font font, int x, int y) {
		int gray = ARGB.opaque(0xAAAAAA); // ChatFormatting.GRAY
		if (!mealStack.isEmpty()) {
			graphics.text(font, servings(), x, y, gray, true);
			graphics.text(font, mealStack.getHoverName(), x + ITEM_SIZE + MARGIN, y + spacing(font) + MARGIN, -1, true);
		} else {
			graphics.text(font, TextUtils.tooltip("cooking_pot.empty"), x, y, gray, true);
		}
	}

	public record CookingPotTooltipComponent(ItemStack mealStack) implements TooltipComponent
	{
	}
}
