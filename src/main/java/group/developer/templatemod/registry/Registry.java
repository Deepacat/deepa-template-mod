package group.developer.templatemod.registry;

import group.developer.templatemod.TemplateMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class Registry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TemplateMod.MODID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TemplateMod.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TemplateMod.MODID);
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, TemplateMod.MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TemplateMod.MODID);

    // Block
    // public static final RegistryObject<Block> ALCHEMY_PROTECTOR = BLOCKS.register("alchemy_protector_upgrade", () ->
    //         new AlchemyProtectorBlock(BlockBehaviour.Properties.of()
    //                 .mapColor(MapColor.COLOR_ORANGE)
    //                 .sound(EmbersSounds.SOLID_METAL)
    //                 .requiresCorrectToolForDrops()
    //                 .strength(1.6f)));

    // BlockItem
    // public static final RegistryObject<Item> ALCHEMY_PROTECTOR_ITEM = ITEMS.register("alchemy_protector_upgrade", () ->
    //         new BlockItem(ALCHEMY_PROTECTOR.get(), new Item.Properties()));

    // Block Entity
    // public static final RegistryObject<BlockEntityType<AlchemyProtectorBlockEntity>> ALCHEMY_PROTECTOR_ENTITY = BLOCK_ENTITY_TYPES.register("alchemy_protector_upgrade", () ->
    //         BlockEntityType.Builder.of(AlchemyProtectorBlockEntity::new, ALCHEMY_PROTECTOR.get())
    //                 .build(null));

    // Creative Tab
    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MODE_TAB.register("templatemod_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Items.SPONGE))
                    .title(Component.translatable("itemgroup." + TemplateMod.MODID))
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .displayItems((params, output) -> {
                        for (RegistryObject<Item> item : ITEMS.getEntries()) {
                            output.accept(item.get());
                        }
                    })
                    .build());

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> ret = BLOCKS.register(name, block);
        registerBlockItem(name, ret);
        return ret;
    }
}
