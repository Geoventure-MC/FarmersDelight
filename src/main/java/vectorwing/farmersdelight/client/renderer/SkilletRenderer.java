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
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import vectorwing.farmersdelight.common.block.StoveBlock;
import vectorwing.farmersdelight.common.block.entity.SkilletBlockEntity;

import java.util.Random;

/** Pile d'objets dans la poêle posée. Portage 26.3 : état de rendu extrait, puis soumis. */
public class SkilletRenderer implements BlockEntityRenderer<SkilletBlockEntity, SkilletRenderer.State>
{
	private final ItemModelResolver itemModelResolver;

	public SkilletRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModelResolver = context.itemModelResolver();
	}

	public static class State extends BlockEntityRenderState
	{
		public Direction direction = Direction.NORTH;
		public ItemStackRenderState item = new ItemStackRenderState();
		public int count;
		public int seed;
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(SkilletBlockEntity skillet, State state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(skillet, state, partialTicks, cameraPosition, breakProgress);
		state.direction = skillet.getBlockState().getValue(StoveBlock.FACING);
		ItemStack stack = skillet.getInventory().getStackInSlot(0);
		state.seed = stack.isEmpty() ? 187 : Item.getId(stack.getItem()) + stack.getDamageValue();
		state.count = stack.isEmpty() ? 0 : getModelCount(stack);
		itemModelResolver.updateForTopItem(state.item, stack, ItemDisplayContext.FIXED, skillet.getLevel(), null, (int) skillet.getBlockPos().asLong());
	}

	@Override
	public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
		if (state.count == 0 || state.item.isEmpty()) return;
		Random random = new Random(state.seed);
		for (int i = 0; i < state.count; i++) {
			poseStack.pushPose();
			float xOffset = (random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
			float zOffset = (random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
			poseStack.translate(0.5F + xOffset, 0.1F + 0.03F * (i + 1), 0.5F + zOffset);
			poseStack.rotateDegrees(Axis.YP, -state.direction.toYRot());
			poseStack.rotateDegrees(Axis.XP, 90.0F);
			poseStack.scale(0.5F, 0.5F, 0.5F);
			state.item.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
			poseStack.popPose();
		}
	}

	protected int getModelCount(ItemStack stack) {
		int modelCount = 1;
		if (stack.getCount() > 1) {
			modelCount += Mth.ceil(((float) stack.getCount() / stack.getMaxStackSize()) * 4);
		}
		return modelCount;
	}
}
