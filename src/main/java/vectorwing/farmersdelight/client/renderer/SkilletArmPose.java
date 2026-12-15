package vectorwing.farmersdelight.client.renderer;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.neoforged.neoforge.client.IArmPoseTransformer;
import vectorwing.farmersdelight.common.item.SkilletItem;

/**
 * Bras qui accompagne le retournement de la poêle.
 * Portage 26.3 : l'état de rendu ne porte plus l'objet ni l'horodatage du retournement ;
 * l'animation suit le temps d'utilisation de l'objet (ticksUsingItem), ce qui donne le même geste.
 */
public class SkilletArmPose implements IArmPoseTransformer
{
	@Override
	public void applyTransform(HumanoidModel<?> model, HumanoidRenderState state, HumanoidArm arm) {
		float animation = Mth.clamp(state.ticksUsingItem(arm) / SkilletItem.FLIP_TIME, 0, 1);
		float xRot = (-Mth.sin(animation * Mth.TWO_PI) * 15 - 20) * Mth.DEG_TO_RAD;
		if (arm == HumanoidArm.LEFT) {
			model.leftArm.xRot = xRot;
		} else {
			model.rightArm.xRot = xRot;
		}
	}
}
