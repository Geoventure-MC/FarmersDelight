package vectorwing.farmersdelight.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.block.state.CanvasSign;

/** Écran d'édition du panneau suspendu en toile, portage 26.3. */
public class HangingCanvasSignEditScreen extends AbstractSignEditScreen
{
	private static final Vector3fc TEXT_SCALE = new Vector3f(0.9F, 0.9F, 0.9F);
	private final Identifier texture;

	public HangingCanvasSignEditScreen(SignBlockEntity sign, SignTextSlot slot, boolean shouldFilter) {
		super(sign, slot, shouldFilter, Component.translatable("hanging_sign.edit"));
		DyeColor dye = sign.getBlockState().getBlock() instanceof CanvasSign canvasSign ? canvasSign.getBackgroundColor() : null;
		this.texture = Identifier.fromNamespaceAndPath(FarmersDelight.MODID, "textures/gui/hanging_signs/canvas" + (dye != null ? "_" + dye.getName() : "") + ".png");
	}

	@Override
	protected float getSignYOffset() {
		return 125.0F;
	}

	@Override
	protected void extractSignBackground(GuiGraphicsExtractor graphics) {
		graphics.pose().translate(0.0F, -13.0F);
		graphics.pose().scale(4.5F, 4.5F);
		graphics.blit(RenderPipelines.GUI_TEXTURED, this.texture, -8, -8, 0.0F, 0.0F, 16, 16, 16, 16);
	}

	@Override
	protected Vector3fc getSignTextScale() {
		return TEXT_SCALE;
	}
}
