package vectorwing.farmersdelight.common.event;

import vectorwing.farmersdelight.common.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.FoodValues;

import java.util.Optional;

@EventBusSubscriber(modid = FarmersDelight.MODID)
public class CommonModBusEvents
{
	@SubscribeEvent
	public static void onModifyDefaultComponents(ModifyDefaultComponentsEvent event) {
		// 26.3 : composteur et combustible sont des composantes d'objet (ex-data maps neoforge:compostables et furnace_fuels).
		event.modify(ModItems.TREE_BARK.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW))));
		event.modify(ModItems.STRAW.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW))));
		event.modify(ModItems.CABBAGE_SEEDS.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW))));
		event.modify(ModItems.TOMATO_SEEDS.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW))));
		event.modify(ModItems.RICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW))));
		event.modify(ModItems.RICE_PANICLE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW))));
		event.modify(ModItems.SANDY_SHRUB.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW))));
		event.modify(ModItems.PUMPKIN_SLICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM))));
		event.modify(ModItems.CABBAGE_LEAF.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM))));
		event.modify(ModItems.KELP_ROLL_SLICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM))));
		event.modify(ModItems.CABBAGE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.ONION.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.TOMATO.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.WILD_CABBAGES.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.WILD_ONIONS.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.WILD_TOMATOES.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.WILD_CARROTS.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.WILD_POTATOES.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.WILD_BEETROOTS.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.WILD_RICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.PIE_CRUST.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM))));
		event.modify(ModItems.RICE_BALE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.SWEET_BERRY_COOKIE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.HONEY_COOKIE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.CAKE_SLICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.APPLE_PIE_SLICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.CHOCOLATE_PIE_SLICE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.RAW_PASTA.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.ROTTEN_TOMATO.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.KELP_ROLL.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH))));
		event.modify(ModItems.APPLE_PIE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE))));
		event.modify(ModItems.SWEET_BERRY_CHEESECAKE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE))));
		event.modify(ModItems.CHOCOLATE_PIE.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE))));
		event.modify(ModItems.DUMPLINGS.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE))));
		event.modify(ModItems.STUFFED_PUMPKIN_BLOCK.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE))));
		event.modify(ModItems.BROWN_MUSHROOM_COLONY.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE))));
		event.modify(ModItems.RED_MUSHROOM_COLONY.get(), (builder, context, it) -> builder.set(DataComponents.COMPOSTABLE, new Compostable(ResolvableInt.fromKey(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE))));
		event.modify(ModItems.STRAW.get(), (builder, context, it) -> builder.set(DataComponents.COOKING_FUEL, new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("minecraft", "cooking/time_dry_plants")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ModItems.CANVAS.get(), (builder, context, it) -> builder.set(DataComponents.COOKING_FUEL, new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("farmersdelight", "cooking/time_canvas")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ModItems.TREE_BARK.get(), (builder, context, it) -> builder.set(DataComponents.COOKING_FUEL, new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("farmersdelight", "cooking/time_tree_bark")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		if (DatagenModLoader.isRunningDataGen()) {
			return;
		}
		if (Configuration.ENABLE_STACKABLE_SOUP_ITEMS.get()) {
			Configuration.SOUP_ITEM_LIST.get().forEach((key) -> {
				Optional<Holder.Reference<Item>> item = BuiltInRegistries.ITEM.get(Identifier.parse(key));
				item.ifPresent(itemReference -> event.modify(itemReference.value(), (builder, context, it) -> builder.set(DataComponents.MAX_STACK_SIZE, 16)));
			});
		}
		event.modify(vectorwing.farmersdelight.common.registry.ModItems.CABBAGE.get(), (builder, context, it) -> builder.set(DataComponents.VILLAGER_FOOD, new net.minecraft.world.food.VillagerFood(1)));
		event.modify(vectorwing.farmersdelight.common.registry.ModItems.TOMATO.get(), (builder, context, it) -> builder.set(DataComponents.VILLAGER_FOOD, new net.minecraft.world.food.VillagerFood(1)));
		event.modify(vectorwing.farmersdelight.common.registry.ModItems.ONION.get(), (builder, context, it) -> builder.set(DataComponents.VILLAGER_FOOD, new net.minecraft.world.food.VillagerFood(1)));
		event.modify(vectorwing.farmersdelight.common.registry.ModItems.RICE.get(), (builder, context, it) -> builder.set(DataComponents.VILLAGER_FOOD, new net.minecraft.world.food.VillagerFood(2)));
		if (Configuration.ENABLE_RABBIT_STEW_BUFF.get()) {
			event.modify(Items.RABBIT_STEW, (builder, context, it) -> builder.set(DataComponents.FOOD, FoodValues.RABBIT_STEW_BUFF));
		}
	}
}
