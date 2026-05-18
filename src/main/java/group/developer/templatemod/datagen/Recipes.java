package group.developer.templatemod.datagen;

import group.developer.templatemod.TemplateMod;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class Recipes extends RecipeProvider implements IConditionBuilder {

    public Recipes(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> consumer) {
        // Vanilla Shapeless recipes
        // ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, Items.MUSHROOM_STEW, 1)
        //         .requires(Ingredient.of(EDRegistry.PLUMP_HELMET.get(), EDRegistry.PLUMP_HELMET_CUT.get()))
        //         .requires(Ingredient.of(EDRegistry.PLUMP_HELMET.get(), EDRegistry.PLUMP_HELMET_CUT.get()))
        //         .requires(Items.BOWL)
        //         .unlockedBy("has_plump_helmet", has(EDRegistry.PLUMP_HELMET.get()))
        //         .save(consumer, getResource("plump_mushroom_stew"));

        // Vanilla Shaped recipes
        // ShapedRecipeBuilder.shaped(RecipeCategory.MISC, EDRegistry.CUTTER.get())
        //         .pattern("CPC")
        //         .pattern("OUO")
        //         .pattern("CBC")
        //         .define('C', RegistryManager.CAMINITE_BRICKS.get())
        //         .define('P', EmbersItemTags.IRON_PLATE)
        //         .define('O', EmbersItemTags.COPPER_PLATE)
        //         .define('U', Blocks.STONECUTTER)
        //         .define('B', Blocks.IRON_BARS)
        //         .unlockedBy("has_caminite_bricks", has(RegistryManager.CAMINITE_BRICKS.get()))
        //         .save(consumer, getResource("cutter"));

        // FD Cooking recipes
        // CookingPotRecipeBuilder.cookingPotRecipe(EDRegistry.EMBER_GRITS.get(), 1, FAST_COOKING, SMALL_EXP)
        //         .addIngredient(ForgeTags.MILK)
        //         .addIngredient(RegistryManager.EMBER_GRIT.get())
        //         .unlockedByAnyIngredient(RegistryManager.EMBER_GRIT.get())
        //         .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
        //         .build(consumer);

        // FD Cutting recipes
        // CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(EDRegistry.PIG_TAIL.get()), Ingredient.of(ForgeTags.TOOLS_KNIVES), Items.STRING, 1)
        //         .addResult(ModItems.STRAW.get())
        //         .addResult(EDRegistry.PIG_TAIL_SEED.get())
        //         .build(consumer);
    }

    public static ResourceLocation getResource(String name) {
        return ResourceLocation.tryBuild(TemplateMod.MODID, name);
    }

    private static void foodSmeltingRecipes(String name, ItemLike ingredient, ItemLike result, float experience, Consumer<FinishedRecipe> consumer) {
        String namePrefix = ResourceLocation.tryBuild(TemplateMod.MODID, name).toString();
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ingredient), RecipeCategory.FOOD, result, experience, 200)
                .unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
                .save(consumer);
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(ingredient), RecipeCategory.FOOD, result, experience, 600)
                .unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
                .save(consumer, namePrefix + "_from_campfire_cooking");
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ingredient), RecipeCategory.FOOD, result, experience, 100)
                .unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(ingredient))
                .save(consumer, namePrefix + "_from_smoking");
    }

    private static void storageBlock(Consumer<FinishedRecipe> consumer, String triggerName, RegistryObject<? extends ItemLike> item, RegistryObject<? extends ItemLike> block) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, block.get(), 1)
                .requires(item.get(), 9)
                .unlockedBy(triggerName, has(item.get()))
                .save(consumer, getResource(item.getId().getPath() + "_to_block"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, item.get(), 9)
                .requires(block.get(), 1)
                .unlockedBy(triggerName, has(item.get()))
                .save(consumer, getResource(block.getId().getPath() + "_to_item"));
    }
}
