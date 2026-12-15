package vectorwing.farmersdelight.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.crafting.CookingPotRecipe;
import vectorwing.farmersdelight.common.crafting.CuttingBoardRecipe;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Tests de fumée du portage 26.3 : les données régénérées ou converties se chargent et le contenu de base tient.
 * Code de test uniquement (source set {@code gametest}, jamais dans le jar).
 */
@EventBusSubscriber(modid = FarmersDelight.MODID)
public final class PortSmokeTests
{
	private static final Map<String, Consumer<GameTestHelper>> TESTS = new LinkedHashMap<>();

	static {
		TESTS.put("cooking_pot_recipe_loads", h -> {
			RecipeHolder<?> holder = recipe(h, "cooking/beef_stew");
			h.assertTrue(holder.value() instanceof CookingPotRecipe, "type inattendu : " + holder.value());
			CookingPotRecipe r = (CookingPotRecipe) holder.value();
			ItemStack out = r.getResultItem(h.getLevel().registryAccess());
			h.assertTrue(out.is(ModItems.BEEF_STEW.get()), "résultat : " + out);
			h.assertTrue(r.getOutputContainer().is(net.minecraft.world.item.Items.BOWL), "contenant : " + r.getOutputContainer());
			h.assertTrue(r.getIngredients().size() == 3, "ingrédients : " + r.getIngredients().size());
			h.succeed();
		});
		TESTS.put("cutting_recipe_loads", h -> {
			long n = h.getLevel().getServer().getRecipeManager().getRecipes().stream()
				.filter(rh -> rh.value() instanceof CuttingBoardRecipe).count();
			h.assertTrue(n > 50, "recettes de découpe chargées : " + n);
			h.succeed();
		});
		TESTS.put("crafting_recipe_loads", h -> {
			recipe(h, "cooking_pot");
			recipe(h, "copper_knife");
			h.succeed();
		});
		TESTS.put("block_entities_attach", h -> {
			BlockPos stove = new BlockPos(0, 1, 0), pot = new BlockPos(0, 2, 0), board = new BlockPos(1, 1, 0), cab = new BlockPos(1, 1, 1);
			h.setBlock(stove, ModBlocks.STOVE.get());
			h.setBlock(pot, ModBlocks.COOKING_POT.get());
			h.setBlock(board, ModBlocks.CUTTING_BOARD.get());
			h.setBlock(cab, ModBlocks.OAK_CABINET.get());
			for (BlockPos p : new BlockPos[]{stove, pot, board, cab}) {
				BlockEntity be = h.getBlockEntity(p, BlockEntity.class);
				h.assertTrue(be != null, "bloc-entité absent en " + p);
			}
			h.succeed();
		});
		TESTS.put("worldgen_entries_load", h -> {
			var access = h.getLevel().registryAccess();
			for (String id : new String[]{"patch_wild_cabbages", "patch_sandy_shrub", "patch_wild_rice", "patch_brown_mushroom_colony"}) {
				h.assertTrue(access.lookupOrThrow(Registries.FEATURE).get(ResourceKey.create(Registries.FEATURE, res(id))).isPresent(), "feature absente : " + id);
			}
			h.assertTrue(access.lookupOrThrow(Registries.PLACED_FEATURE).get(ResourceKey.create(Registries.PLACED_FEATURE, res("patch_wild_cabbages"))).isPresent(), "placed_feature absente");
			h.succeed();
		});
		TESTS.put("item_components", h -> {
			h.assertTrue(new ItemStack(ModItems.CABBAGE_LEAF.get()).has(DataComponents.COMPOSTABLE), "feuille de chou non compostable");
			h.assertTrue(new ItemStack(ModItems.STRAW.get()).has(DataComponents.COOKING_FUEL), "paille non combustible");
			ItemStack knife = new ItemStack(ModItems.COPPER_KNIFE.get());
			h.assertTrue(knife.is(ModTags.Items.KNIVES), "couteau en cuivre hors du tag des couteaux");
			h.succeed();
		});
	}

	private static RecipeHolder<?> recipe(GameTestHelper h, String path) {
		ResourceKey<Recipe<?>> key = ResourceKey.create(Registries.RECIPE, res(path));
		var holder = h.getLevel().getServer().getRecipeManager().byKey(key);
		h.assertTrue(holder.isPresent(), "recette absente : " + key.identifier());
		return holder.get();
	}

	private static Identifier res(String path) {
		return Identifier.fromNamespaceAndPath(FarmersDelight.MODID, path);
	}

	@SubscribeEvent
	public static void onRegisterFunctions(RegisterEvent event) {
		TESTS.forEach((name, fn) -> event.register(Registries.TEST_FUNCTION, res(name), () -> fn));
	}

	@SubscribeEvent
	public static void onRegisterTests(RegisterGameTestsEvent event) {
		Holder<TestEnvironmentDefinition<?>> env = event.registerEnvironment(res("port_smoke"));
		TESTS.keySet().forEach(name -> event.registerTest(res(name),
			new FunctionGameTestInstance(ResourceKey.create(Registries.TEST_FUNCTION, res(name)), new TestData<>(env, Identifier.withDefaultNamespace("empty"), 100, 0, true))));
	}
}
