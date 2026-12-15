package vectorwing.farmersdelight.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import vectorwing.farmersdelight.common.block.StoveBlock;
import vectorwing.farmersdelight.common.block.entity.AbstractStoveBlockEntity;

/** Objets posés sur le fourneau. Portage 26.3 : état de rendu extrait, puis soumis. */
public class DefaultStoveRenderer<T extends AbstractStoveBlockEntity> implements BlockEntityRenderer<T, DefaultStoveRenderer.State>
{
	private static final float SIZE = 0.375F;
	private final ItemModelResolver itemModelResolver;

	public DefaultStoveRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModelResolver = context.itemModelResolver();
	}

	public static class State extends BlockEntityRenderState
	{
		public Direction direction = Direction.NORTH;
		public List<ItemStackRenderState> items = new ArrayList<>();
		public List<Vec2> offsets = new ArrayList<>();
		public int topLight;
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(T stove, State state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(stove, state, partialTicks, cameraPosition, breakProgress);
		state.direction = stove.getBlockState().getValue(StoveBlock.FACING).getOpposite();
		state.items = new ArrayList<>();
		state.offsets = new ArrayList<>();
		state.topLight = stove.getLevel() != null ? net.minecraft.util.LightCoordsUtil.getLightCoords(stove.getLevel(), stove.getBlockPos().above()) : state.lightCoords;
		var items = stove.getItems();
		int seed = (int) stove.getBlockPos().asLong();
		for (int i = 0; i < items.getSlots(); ++i) {
			ItemStack stack = items.getStackInSlot(i);
			if (stack.isEmpty()) continue;
			ItemStackRenderState itemState = new ItemStackRenderState();
			itemModelResolver.updateForTopItem(itemState, stack, ItemDisplayContext.FIXED, stove.getLevel(), null, seed + i);
			state.items.add(itemState);
			state.offsets.add(stove.getStoveItemOffset(i));
		}
	}

	@Override
	public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
		for (int i = 0; i < state.items.size(); ++i) {
			poseStack.pushPose();
			poseStack.translate(0.5F, 1.02F, 0.5F);
			poseStack.rotateDegrees(Axis.YP, -state.direction.toYRot());
			poseStack.rotateDegrees(Axis.XP, 90.0F);
			Vec2 offset = state.offsets.get(i);
			poseStack.translate(offset.x, offset.y, 0.0F);
			poseStack.scale(SIZE, SIZE, SIZE);
			state.items.get(i).submit(poseStack, collector, state.topLight, OverlayTexture.NO_OVERLAY, 0);
			poseStack.popPose();
		}
	}
}
