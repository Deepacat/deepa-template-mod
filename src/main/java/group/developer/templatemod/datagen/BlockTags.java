package group.developer.templatemod.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import group.developer.templatemod.TemplateMod;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class BlockTags extends BlockTagsProvider {
    public BlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, TemplateMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
//        tag(BlockTags.CROPS).add(
//                EDRegistry.PLUMP_HELMET_CROP.get(),
//                EDRegistry.PIG_TAIL_CROP.get()
//        );
//        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
//                EDRegistry.CUTTER.get()
//        );
//        tag(RELOCATION_NOT_SUPPORTED).add(
//                EDRegistry.CUTTER.get()
//        );
//        tag(MECH_CORE_PROXYABLE_TOP).add(
//                EDRegistry.CUTTER.get());
    }
}
