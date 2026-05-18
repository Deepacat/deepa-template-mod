package group.developer.templatemod.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import group.developer.templatemod.TemplateMod;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ItemTags extends ItemTagsProvider {
    public ItemTags(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, TemplateMod.MODID, existingFileHelper);
    }
    // public static final TagKey<Item> RAW_MEAT = net.minecraft.tags.ItemTags.create(ResourceLocation.tryBuild("forge", "foods/raw_meat"));
    // public static final TagKey<Item> COOKED_MEAT = net.minecraft.tags.ItemTags.create(ResourceLocation.tryBuild("forge", "foods/cooked_meat"));

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // tag(COOKED_MEAT).addTags(
        //   ForgeTags.COOKED_BACON,
        //   ForgeTags.COOKED_BEEF,
        //   ForgeTags.COOKED_CHICKEN,
        //   ForgeTags.COOKED_FISHES,
        //   ForgeTags.COOKED_MUTTON,
        //   ForgeTags.COOKED_PORK
        // ).add(EDRegistry.COOKED_TRANSMOG_MEAT.get());
        // tag(Tags.Items.MUSHROOMS).add(EDRegistry.PLUMP_HELMET.get(), EDRegistry.PLUMP_HELMET_CUT.get());
        // tag(ForgeTags.TOOLS_KNIVES).add(EDRegistry.SILVER_KNIFE.get(), EDRegistry.DAWNSTONE_KNIFE.get()/*, EDRegistry.CLOCKWORK_KNIFE.get()*/);
    }
}
