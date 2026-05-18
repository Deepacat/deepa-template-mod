package group.developer.templatemod.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import group.developer.templatemod.TemplateMod;

public class ItemModels extends ItemModelProvider {

    public ItemModels(PackOutput gen, ExistingFileHelper existingFileHelper) {
        super(gen, TemplateMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
//        itemWithTexture(EDRegistry.PLUMP_HELMET, "plump_helmet");
//        itemWithTexture(EDRegistry.PLUMP_HELMET_SEED, "plump_helmet_seed");
//        itemWithTexture(EDRegistry.PIG_TAIL, "pig_tail");
//        itemWithTexture(EDRegistry.PIG_TAIL_SEED, "pig_tail_seed");
//
//        toolWithTexture(EDRegistry.SILVER_KNIFE, "silver_knife");
//
//        itemWithTexture(EDRegistry.EMBER_GRITS, "ember_grits");
    }

    public void itemWithTexture(RegistryObject<? extends Item> registryObject, String texture) {
        itemWithTexture(registryObject, "item/generated", texture);
    }
    public void itemWithTexture(RegistryObject<? extends Item> registryObject, String model, String... textures) {
        ResourceLocation id = registryObject.getId();
        for (int i = 0; i < textures.length; i++) {
            ResourceLocation textureLocation = ResourceLocation.tryBuild(id.getNamespace(), "item/" + textures[i]);
            singleTexture(id.getPath(), ResourceLocation.parse(model), "layer"+i, textureLocation);
        }
    }
    public void toolWithTexture(RegistryObject<? extends Item> registryObject, String... textures) {
        itemWithTexture(registryObject, "item/handheld", textures);
    }
}
