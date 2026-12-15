package vectorwing.farmersdelight.data.advancement;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.advancements.*;
import net.minecraft.advancements.triggers.*;
import net.minecraft.advancements.predicates.*;
import net.minecraft.advancements.predicates.entity.*;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import org.jspecify.annotations.NullMarked;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.advancement.CuttingBoardTrigger;
import vectorwing.farmersdelight.common.block.TomatoBlock;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModEffects;
import vectorwing.farmersdelight.common.registry.ModEntityTypes;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.Optional;
import java.util.function.Consumer;

@NullMarked
@SuppressWarnings("unused")
public class FDAdvancementGenerator extends AdvancementSubProvider
{
	public FDAdvancementGenerator(BootstrapContext<Advancement> output) {
		super(output);
	}

	@Override
	public void generate() {
		HolderGetter<Item> holderGetter = output.lookup(Registries.ITEM);
		HolderGetter<net.minecraft.world.level.block.Block> blocks = output.lookup(Registries.BLOCK);
		HolderGetter<net.minecraft.world.entity.EntityType<?>> entityTypes = output.lookup(Registries.ENTITY_TYPE);

		AdvancementHolder farmersDelight = Advancement.Builder.advancement()
				.rootDisplay(ModItems.COOKING_POT.get(),
						TextUtils.advancement("root.title"),
						TextUtils.advancement("root.description"),
						Identifier.parse("minecraft:block/bricks"),
						AdvancementType.TASK, false, false, false)
				.addCriterion("seeds", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{}))
				.save(this.output, FarmersDelight.MODID + ":main/root");

		// Harvesting Branch
		AdvancementHolder huntAndGather = getAdvancement(farmersDelight, ModItems.FLINT_KNIFE.get(), "craft_knife", AdvancementType.TASK, true, true, false)
				.addCriterion("flint_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.FLINT_KNIFE.get()))
				.addCriterion("iron_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.IRON_KNIFE.get()))
				.addCriterion("diamond_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.DIAMOND_KNIFE.get()))
				.addCriterion("golden_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.GOLDEN_KNIFE.get()))
				.addCriterion("netherite_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.NETHERITE_KNIFE.get()))
				.requirements(AdvancementRequirements.Strategy.OR)
				.save(this.output, FarmersDelight.MODID + ":main/craft_knife");

		AdvancementHolder graspingAtStraws = getAdvancement(huntAndGather, ModItems.STRAW.get(), "harvest_straw", AdvancementType.TASK, true, false, false)
				.addCriterion("harvest_straw", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.STRAW.get()))
				.save(this.output, FarmersDelight.MODID + ":main/harvest_straw");

		AdvancementHolder advancedComposting = getAdvancement(graspingAtStraws, ModItems.ORGANIC_COMPOST.get(), "place_organic_compost", AdvancementType.TASK, true, false, false)
				.addCriterion("place_organic_compost", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.ORGANIC_COMPOST.get()))
				.save(this.output, FarmersDelight.MODID + ":main/place_organic_compost");

		AdvancementHolder plantFood = getAdvancement(advancedComposting, ModItems.RICH_SOIL.get(), "get_rich_soil", AdvancementType.GOAL, true, true, false)
				.addCriterion("get_rich_soil", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.RICH_SOIL.get()))
				.save(this.output, FarmersDelight.MODID + ":main/get_rich_soil");

		AdvancementHolder wildButcher = getAdvancement(huntAndGather, ModItems.HAM.get(), "get_ham", AdvancementType.TASK, true, false, false)
				.addCriterion("ham", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.HAM.get()))
				.addCriterion("smoked_ham", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.SMOKED_HAM.get()))
				.requirements(AdvancementRequirements.Strategy.OR)
				.save(this.output, FarmersDelight.MODID + ":main/get_ham");

		AdvancementHolder watchYourFingers = getAdvancement(huntAndGather, ModItems.CUTTING_BOARD.get(), "use_cutting_board", AdvancementType.TASK, true, false, false)
				.addCriterion("cutting_board", CuttingBoardTrigger.TriggerInstance.simple())
				.save(this.output, FarmersDelight.MODID + ":main/use_cutting_board");

		AdvancementHolder cantTakeTheHeat = getAdvancement(watchYourFingers, ModItems.NETHERITE_KNIFE.get(), "obtain_netherite_knife", AdvancementType.CHALLENGE, true, true, false)
				.addCriterion("obtain_netherite_knife", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.NETHERITE_KNIFE.get()))
				.rewards(AdvancementRewards.Builder.experience(200))
				.save(this.output, FarmersDelight.MODID + ":main/obtain_netherite_knife");

		// Farming Branch
		AdvancementHolder cropsOfTheWild = getAdvancement(farmersDelight, ModItems.WILD_ONIONS.get(), "get_fd_seed", AdvancementType.TASK, true, true, false)
				.addCriterion("cabbage_seeds", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CABBAGE_SEEDS.get()))
				.addCriterion("tomato_seeds", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.TOMATO_SEEDS.get()))
				.addCriterion("onion", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.ONION.get()))
				.addCriterion("rice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.RICE.get()))
				.requirements(AdvancementRequirements.Strategy.OR)
				.save(this.output, FarmersDelight.MODID + ":main/get_fd_seed");

		AdvancementHolder fungusAmongUs = getAdvancement(cropsOfTheWild, ModItems.RED_MUSHROOM_COLONY.get(), "get_mushroom_colony", AdvancementType.TASK, true, false, false)
				.addCriterion("brown_mushroom_colony", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.BROWN_MUSHROOM_COLONY.get()))
				.addCriterion("red_mushroom_colony", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.RED_MUSHROOM_COLONY.get()))
				.requirements(AdvancementRequirements.Strategy.OR)
				.save(this.output, FarmersDelight.MODID + ":main/get_mushroom_colony");

		AdvancementHolder dippingYourRoots = getAdvancement(cropsOfTheWild, ModItems.RICE.get(), "plant_rice", AdvancementType.TASK, true, false, false)
				.addCriterion("plant_rice", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.RICE_CROP.get()))
				.save(this.output, FarmersDelight.MODID + ":main/plant_rice");

		AdvancementHolder tallmato = getAdvancement(cropsOfTheWild, ModItems.TOMATO.get(), "harvest_ropelogged_tomato", AdvancementType.TASK, true, false, false)
				.addCriterion("harvest_ropelogged_tomato", CriteriaTriggers.DEFAULT_BLOCK_USE.createCriterion(
						new DefaultBlockInteractionTrigger.TriggerInstance(
								Optional.empty(),
								Optional.of(
										net.minecraft.core.Holder.direct(
												LocationCheck.checkLocation(
														LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(blocks, ModBlocks.TOMATO_CROP_ON_ROPE.get()).setProperties(
																StatePropertiesPredicate.Builder.properties()
																		.hasProperty(TomatoBlock.VINE_AGE, 0)
														))
												).build()
										)
								)
						)
				))
				.save(this.output, FarmersDelight.MODID + ":main/harvest_ropelogged_tomato");

		AdvancementHolder booHiss = getAdvancement(tallmato, ModItems.ROTTEN_TOMATO.get(), "hit_raider_with_rotten_tomato", AdvancementType.TASK, true, true, false)
				.addCriterion("hit_raider_with_rotten_tomato", PlayerHurtEntityTrigger.TriggerInstance.playerHurtEntity(
						Optional.of(DamagePredicate.Builder.damageInstance()
								.type(DamageSourcePredicate.Builder.damageType().tag(TagPredicate.is(this.damageTypes, DamageTypeTags.IS_PROJECTILE)).direct(EntityPredicate.Builder.entity().of(entityTypes, ModEntityTypes.ROTTEN_TOMATO.get()))).build()),
						Optional.of(EntityPredicate.Builder.entity().of(entityTypes, EntityTypeTags.RAIDERS).build())))
				.save(this.output, FarmersDelight.MODID + ":main/hit_raider_with_rotten_tomato");

		AdvancementHolder cropRotation = getAdvancement(dippingYourRoots, ModItems.CABBAGE.get(), "plant_all_crops", AdvancementType.CHALLENGE, true, true, false)
				.addCriterion("wheat", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.WHEAT))
				.addCriterion("beetroot", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.BEETROOTS))
				.addCriterion("carrot", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.CARROTS))
				.addCriterion("potato", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.POTATOES))
				.addCriterion("cabbage", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.CABBAGE_CROP.get()))
				.addCriterion("tomato", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.BUDDING_TOMATO_CROP.get()))
				.addCriterion("onion", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.ONION_CROP.get()))
				.addCriterion("rice", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.RICE_CROP.get()))
				.addCriterion("melon", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.MELON_STEM))
				.addCriterion("pumpkin", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.PUMPKIN_STEM))
				.addCriterion("sweet_berries", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.SWEET_BERRY_BUSH))
				.addCriterion("sugar_cane", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.SUGAR_CANE))
				.addCriterion("kelp", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.KELP))
				.addCriterion("cocoa", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.COCOA))
				.addCriterion("nether_wart", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.NETHER_WART))
				.addCriterion("chorus_flower", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.CHORUS_FLOWER))
				.addCriterion("brown_mushroom", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.BROWN_MUSHROOM))
				.addCriterion("red_mushroom", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.RED_MUSHROOM))
				.addCriterion("glow_berries", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.CAVE_VINES))
				.rewards(AdvancementRewards.Builder.experience(100))
				.save(this.output, FarmersDelight.MODID + ":main/plant_all_crops");

		// Cooking Branch
		AdvancementHolder bonfireLit = getAdvancement(farmersDelight, Blocks.CAMPFIRE, "place_campfire", AdvancementType.TASK, true, true, false)
				.addCriterion("campfire", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.CAMPFIRE))
				.addCriterion("soul_campfire", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, Blocks.SOUL_CAMPFIRE))
				.requirements(AdvancementRequirements.Strategy.OR)
				.save(this.output, FarmersDelight.MODID + ":main/place_campfire");

		AdvancementHolder portableCooking = getAdvancement(bonfireLit, ModItems.SKILLET.get(), "use_skillet", AdvancementType.TASK, true, false, false)
				.addCriterion("skillet", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.SKILLET.get()))
				.save(this.output, FarmersDelight.MODID + ":main/use_skillet");

		AdvancementHolder sizzlingHot = getAdvancement(portableCooking, ModItems.SKILLET.get(), "place_skillet", AdvancementType.TASK, true, false, false)
				.addCriterion("skillet", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.SKILLET.get()))
				.save(this.output, FarmersDelight.MODID + ":main/place_skillet");

		AdvancementHolder dinnerIsServed = getAdvancement(bonfireLit, ModItems.COOKING_POT.get(), "place_cooking_pot", AdvancementType.GOAL, true, true, false)
				.addCriterion("cooking_pot", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.COOKING_POT.get()))
				.save(this.output, FarmersDelight.MODID + ":main/place_cooking_pot");

		AdvancementHolder nourishing = getAdvancement(dinnerIsServed, ModItems.STEAK_AND_POTATOES.get(), "eat_nourishing_food", AdvancementType.TASK, true, false, false)
				.addCriterion("nourishment", EffectsChangedTrigger.TriggerInstance.hasEffects(MobEffectsPredicate.Builder.effects().and(ModEffects.NOURISHMENT)))
				.save(this.output, FarmersDelight.MODID + ":main/eat_nourishing_food");

		AdvancementHolder gloriousFeast = getAdvancement(nourishing, ModItems.ROAST_CHICKEN_BLOCK.get(), "place_feast", AdvancementType.TASK, true, true, false)
				.addCriterion("roast_chicken", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.ROAST_CHICKEN_BLOCK.get()))
				.addCriterion("stuffed_pumpkin", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.STUFFED_PUMPKIN_BLOCK.get()))
				.addCriterion("honey_glazed_ham", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.HONEY_GLAZED_HAM_BLOCK.get()))
				.addCriterion("shepherds_pie", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.SHEPHERDS_PIE_BLOCK.get()))
				.addCriterion("gleaming_salad", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.GLEAMING_SALAD_BLOCK.get()))
				.addCriterion("rice_roll_medley", ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(blocks, ModBlocks.RICE_ROLL_MEDLEY_BLOCK.get()))
				.requirements(AdvancementRequirements.Strategy.OR)
				.save(this.output, FarmersDelight.MODID + ":main/place_feast");

		AdvancementHolder masterChef = getAdvancement(gloriousFeast, ModItems.HONEY_GLAZED_HAM.get(), "master_chef", AdvancementType.CHALLENGE, true, true, false)
				.addCriterion("mixed_salad", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.MIXED_SALAD.get()))
				.addCriterion("cooked_rice", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.COOKED_RICE.get()))
				.addCriterion("bone_broth", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.BONE_BROTH.get()))
				.addCriterion("beef_stew", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.BEEF_STEW.get()))
				.addCriterion("vegetable_soup", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.VEGETABLE_SOUP.get()))
				.addCriterion("fish_stew", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.FISH_STEW.get()))
				.addCriterion("chicken_soup", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.CHICKEN_SOUP.get()))
				.addCriterion("fried_rice", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.FRIED_RICE.get()))
				.addCriterion("pumpkin_soup", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.PUMPKIN_SOUP.get()))
				.addCriterion("baked_cod_stew", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.BAKED_COD_STEW.get()))
				.addCriterion("noodle_soup", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.NOODLE_SOUP.get()))
				.addCriterion("onion_soup", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.ONION_SOUP.get()))
				.addCriterion("bacon_and_eggs", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.BACON_AND_EGGS.get()))
				.addCriterion("ratatouille", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.RATATOUILLE.get()))
				.addCriterion("steak_and_potatoes", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.STEAK_AND_POTATOES.get()))
				.addCriterion("pasta_with_meatballs", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.PASTA_WITH_MEATBALLS.get()))
				.addCriterion("pasta_with_mutton_chop", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.PASTA_WITH_MUTTON_CHOP.get()))
				.addCriterion("mushroom_rice", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.MUSHROOM_RICE.get()))
				.addCriterion("roasted_mutton_chops", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.ROASTED_MUTTON_CHOPS.get()))
				.addCriterion("vegetable_noodles", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.VEGETABLE_NOODLES.get()))
				.addCriterion("squid_ink_pasta", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.SQUID_INK_PASTA.get()))
				.addCriterion("grilled_salmon", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.GRILLED_SALMON.get()))
				.addCriterion("roast_chicken", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.ROAST_CHICKEN.get()))
				.addCriterion("stuffed_pumpkin", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.STUFFED_PUMPKIN.get()))
				.addCriterion("honey_glazed_ham", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.HONEY_GLAZED_HAM.get()))
				.addCriterion("shepherds_pie", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.SHEPHERDS_PIE.get()))
				.addCriterion("gleaming_salad", ConsumeItemTrigger.TriggerInstance.usedItem(holderGetter, ModItems.GLEAMING_SALAD.get()))
				.rewards(AdvancementRewards.Builder.experience(200))
				.save(this.output, FarmersDelight.MODID + ":main/master_chef");
	}

	protected static Advancement.Builder getAdvancement(AdvancementHolder parent, ItemLike display, String name, AdvancementType frame, boolean showToast, boolean announceToChat, boolean hidden) {
		return Advancement.Builder.advancement().parent(parent).display(display.asItem(),
				TextUtils.advancement(name + ".title"),
				TextUtils.advancement(name + ".description"),
				frame, showToast, announceToChat, hidden);
	}

}
