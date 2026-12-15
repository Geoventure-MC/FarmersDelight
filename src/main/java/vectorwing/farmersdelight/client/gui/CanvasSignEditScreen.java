package vectorwing.farmersdelight.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.PlainSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.block.state.CanvasSign;

/** Écran d'édition du panneau en toile. Portage 26.3 : fond en texture d'interface (textures/gui/signs), comme le vanilla. */
public class CanvasSignEditScreen extends AbstractSignEditScreen
{
	private static final Vector3fc TEXT_SCALE = new Vector3f(0.9765628F, 0.9765628F, 0.9765628F);
	private final Identifier texture;
	private final int displayedHeight;

	public CanvasSignEditScreen(SignBlockEntity sign, SignTextSlot slot, boolean shouldFilter) {
		super(sign, slot, shouldFilter);
		DyeColor dye = sign.getBlockState().getBlock() instanceof CanvasSign canvasSign ? canvasSign.getBackgroundColor() : null;
		this.texture = Identifier.fromNamespaceAndPath(FarmersDelight.MODID, "textures/gui/signs/canvas" + (dye != null ? "_" + dye.getName() : "") + ".png");
		this.displayedHeight = PlainSignBlock.getAttachmentPoint(sign.getBlockState()) == PlainSignBlock.Attachment.WALL ? 12 : 26;
	}

	@Override
	protected float getSignYOffset() {
		return 90.0F;
	}

	@Override
	protected void extractSignBackground(GuiGraphicsExtractor graphics) {
		graphics.pose().translate(0.0F, 27.0F);
		graphics.pose().scale(3.9F, 3.9F);
		graphics.blit(RenderPipelines.GUI_TEXTURED, this.texture, -12, -13, 0.0F, 0.0F, 24, this.displayedHeight, 24, 26);
	}

	@Override
	protected Vector3fc getSignTextScale() {
		return TEXT_SCALE;
	}
}
