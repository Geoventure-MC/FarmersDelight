package vectorwing.farmersdelight.data.loot;

import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction;
import vectorwing.farmersdelight.common.registry.ModChestLootTables;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.BiConsumer;

public class FDChestLoot implements LootTableSubProvider
{

	protected final LootTableSubProvider.Context output;
	protected final net.minecraft.core.HolderGetter<net.minecraft.world.item.enchantment.Enchantment> registries;

	public FDChestLoot(LootTableSubProvider.Context output) {
		this.output = output;
		this.registries = output.lookup(net.minecraft.core.registries.Registries.ENCHANTMENT);
	}

	@Override
	public void run() {
		output.accept(ModChestLootTables.ABANDONED_MINESHAFT, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(LootItem.lootTableItem(ModItems.COOKING_POT.get()))
						.add(LootItem.lootTableItem(ModItems.SKILLET.get())
								.apply(SetItemDamageFunction.setDamage(ContextFloatProviders.between(0.15F, 0.8F))))
						.add(EmptyLootItem.emptyItem().setWeight(6)))
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 4))
						.add(LootItem.lootTableItem(ModItems.TOMATO_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(LootItem.lootTableItem(ModItems.CABBAGE_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(LootItem.lootTableItem(ModItems.RICE.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(EmptyLootItem.emptyItem().setWeight(2))
				).withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(3))
						.add(LootItem.lootTableItem(ModItems.ROPE.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 12))))
						.add(EmptyLootItem.emptyItem().setWeight(2))
				));

		output.accept(ModChestLootTables.BASTION_HOGLIN_STABLE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(LootItem.lootTableItem(ModItems.DIAMOND_KNIFE.get())
								.apply(SetItemDamageFunction.setDamage(ContextFloatProviders.between(0.15F, 0.8F)))
								.apply(EnchantRandomlyFunction.randomApplicableEnchantment(registries)))
						.add(LootItem.lootTableItem(ModItems.GOLDEN_KNIFE.get()).setWeight(2)
								.apply(EnchantRandomlyFunction.randomApplicableEnchantment(registries)))
						.add(EmptyLootItem.emptyItem().setWeight(2))

				).withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 2))
						.add(LootItem.lootTableItem(ModItems.HAM.get()).setWeight(4)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 5))))
						.add(LootItem.lootTableItem(ModItems.SMOKED_HAM.get()).setWeight(2)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 5))))
						.add(EmptyLootItem.emptyItem().setWeight(2))
				));

		output.accept(ModChestLootTables.BASTION_TREASURE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(LootItem.lootTableItem(ModItems.DIAMOND_KNIFE.get())
								.apply(SetItemDamageFunction.setDamage(ContextFloatProviders.between(0.8F, 1.0F)))
								.apply(EnchantRandomlyFunction.randomApplicableEnchantment(registries)))
						.add(LootItem.lootTableItem(ModItems.DIAMOND_KNIFE.get()))
						.add(EmptyLootItem.emptyItem().setWeight(6))
				));

		output.accept(ModChestLootTables.END_CITY_TREASURE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(LootItem.lootTableItem(ModItems.DIAMOND_KNIFE.get())
								.apply(EnchantWithLevelsFunction.enchantWithLevels(registries, ContextIntProviders.between(20, 39))))
						.add(LootItem.lootTableItem(ModItems.IRON_KNIFE.get())
								.apply(EnchantWithLevelsFunction.enchantWithLevels(registries, ContextIntProviders.between(20, 39))))
						.add(EmptyLootItem.emptyItem().setWeight(6))
				));

		output.accept(ModChestLootTables.PILLAGER_OUTPOST, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 2))
						.add(LootItem.lootTableItem(ModItems.ONION.get()).setWeight(5)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(4, 12))))
						.add(LootItem.lootTableItem(ModItems.ONION_CRATE.get()).setWeight(2)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
						.add(EmptyLootItem.emptyItem().setWeight(2))
				));

		output.accept(ModChestLootTables.RUINED_PORTAL, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(LootItem.lootTableItem(ModItems.GOLDEN_KNIFE.get())
								.apply(EnchantRandomlyFunction.randomApplicableEnchantment(registries)))
						.add(EmptyLootItem.emptyItem().setWeight(3))
				));

		output.accept(ModChestLootTables.SHIPWRECK_SUPPLY, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 2))
						.add(LootItem.lootTableItem(ModItems.TOMATO_SEEDS.get()).setWeight(6)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(LootItem.lootTableItem(ModItems.CABBAGE_SEEDS.get()).setWeight(6)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(LootItem.lootTableItem(ModItems.ONION.get()).setWeight(6)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(LootItem.lootTableItem(ModItems.RICE.get()).setWeight(6)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
				).withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 3))
						.add(LootItem.lootTableItem(ModItems.ROPE.get()).setWeight(2)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(4, 12))))
						.add(EmptyLootItem.emptyItem().setWeight(1))
				));

		output.accept(ModChestLootTables.SIMPLE_DUNGEON, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 4))
						.add(LootItem.lootTableItem(ModItems.TOMATO_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(LootItem.lootTableItem(ModItems.CABBAGE_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))
						.add(EmptyLootItem.emptyItem().setWeight(2))
				).withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(3))
						.add(LootItem.lootTableItem(ModItems.ROPE.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 12))))
						.add(EmptyLootItem.emptyItem().setWeight(2))
				));

		output.accept(ModChestLootTables.VILLAGE_BUTCHER, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.exactly(1))
						.add(LootItem.lootTableItem(ModItems.FLINT_KNIFE.get()))
						.add(LootItem.lootTableItem(ModItems.IRON_KNIFE.get()))
						.add(EmptyLootItem.emptyItem()))
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 2))
						.add(LootItem.lootTableItem(ModItems.HAM.get()))
						.add(LootItem.lootTableItem(ModItems.MINCED_BEEF.get()).setWeight(3)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 6))))
						.add(LootItem.lootTableItem(ModItems.BACON.get()).setWeight(3)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 6))))
						.add(LootItem.lootTableItem(ModItems.MUTTON_CHOPS.get()).setWeight(3)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 6))))
						.add(EmptyLootItem.emptyItem())));

		output.accept(ModChestLootTables.VILLAGE_DESERT_HOUSE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 3))
						.add(LootItem.lootTableItem(ModItems.TOMATO_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
						.add(LootItem.lootTableItem(ModItems.RICE.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))));

		output.accept(ModChestLootTables.VILLAGE_PLAINS_HOUSE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 3))
						.add(LootItem.lootTableItem(ModItems.ONION.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
						.add(LootItem.lootTableItem(ModItems.TOMATO_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))));

		output.accept(ModChestLootTables.VILLAGE_SAVANNA_HOUSE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 3))
						.add(LootItem.lootTableItem(ModItems.TOMATO_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
						.add(LootItem.lootTableItem(ModItems.CABBAGE_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))));

		output.accept(ModChestLootTables.VILLAGE_SNOWY_HOUSE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 3))
						.add(LootItem.lootTableItem(ModItems.ONION.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
						.add(LootItem.lootTableItem(ModItems.CABBAGE_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))));

		output.accept(ModChestLootTables.VILLAGE_TAIGA_HOUSE, LootTable.lootTable()
				.withPool(LootPool.lootPool()
						.setRolls(ContextIntProviders.between(1, 3))
						.add(LootItem.lootTableItem(ModItems.CABBAGE_SEEDS.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))
						.add(LootItem.lootTableItem(ModItems.RICE.get())
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))))));
	}
}
