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
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import vectorwing.farmersdelight.common.block.CuttingBoardBlock;
import vectorwing.farmersdelight.common.block.entity.CuttingBoardBlockEntity;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.Random;

/** Objet posé ou outil planté sur la planche. Portage 26.3 : état de rendu extrait, puis soumis. */
public class CuttingBoardRenderer implements BlockEntityRenderer<CuttingBoardBlockEntity, CuttingBoardRenderer.State>
{
	private final ItemModelResolver itemModelResolver;

	public CuttingBoardRenderer(BlockEntityRendererProvider.Context context) {
		this.itemModelResolver = context.itemModelResolver();
	}

	public enum Pose { LAYING, BLOCK, CARVED }

	public static class State extends BlockEntityRenderState
	{
		public Direction direction = Direction.NORTH;
		public ItemStackRenderState item = new ItemStackRenderState();
		public Pose pose = Pose.LAYING;
		public float carveAngle = 180.0F;
		public int count;
		public int seed;
	}

	@Override
	public State createRenderState() {
		return new State();
	}

	@Override
	public void extractRenderState(CuttingBoardBlockEntity board, State state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
		BlockEntityRenderer.super.extractRenderState(board, state, partialTicks, cameraPosition, breakProgress);
		ItemStack stack = board.getStoredItem();
		state.count = stack.isEmpty() ? 0 : getModelCount(stack);
		if (stack.isEmpty()) return;
		state.direction = board.getBlockState().getValue(CuttingBoardBlock.FACING).getOpposite();
		state.seed = Item.getId(stack.getItem()) + stack.getDamageValue();
		itemModelResolver.updateForTopItem(state.item, stack, ItemDisplayContext.FIXED, board.getLevel(), null, (int) board.getBlockPos().asLong());
		if (board.isItemCarvingBoard()) {
			state.pose = Pose.CARVED;
			if (stack.is(ItemTags.PICKAXES) || stack.is(ItemTags.HOES)) state.carveAngle = 225.0F;
			else if (stack.getItem() instanceof TridentItem) state.carveAngle = 135.0F;
			else state.carveAngle = 180.0F;
		} else if (state.item.usesBlockLight() && !stack.is(ModTags.Items.FLAT_ON_CUTTING_BOARD)) {
			// 26.3 : « isGui3d » n'existe plus ; un modèle éclairé comme un bloc est traité en bloc.
			state.pose = Pose.BLOCK;
		} else {
			state.pose = Pose.LAYING;
		}
	}

	@Override
	public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
		if (state.count == 0 || state.item.isEmpty()) return;
		Random random = new Random(state.seed);
		for (int i = 0; i < state.count; i++) {
			poseStack.pushPose();
			float xOffset = state.count == 1 ? 0 : (random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
			float zOffset = state.count == 1 ? 0 : (random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
			switch (state.pose) {
				case CARVED -> {
					poseStack.translate(0.5F, 0.23F, 0.5F);
					poseStack.rotateDegrees(Axis.YP, -state.direction.toYRot() + 180);
					poseStack.rotateDegrees(Axis.ZP, state.carveAngle);
					poseStack.scale(0.6F, 0.6F, 0.6F);
				}
				case BLOCK -> {
					poseStack.translate(0.5F + xOffset, 0.27F + 0.03F * (i + 1), 0.5F + zOffset);
					poseStack.rotateDegrees(Axis.YP, -state.direction.toYRot());
					poseStack.scale(0.8F, 0.8F, 0.8F);
				}
				case LAYING -> {
					poseStack.translate(0.5F + xOffset, 0.08F + 0.03F * (i + 1), 0.5F + zOffset);
					poseStack.rotateDegrees(Axis.YP, -state.direction.toYRot());
					poseStack.rotateDegrees(Axis.XP, 90.0F);
					poseStack.scale(0.6F, 0.6F, 0.6F);
				}
			}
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
