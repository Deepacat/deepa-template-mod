package group.developer.templatemod.datagen;

import group.developer.templatemod.TemplateMod;
import group.developer.templatemod.registry.Registry;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.SoundDefinition;
import net.minecraftforge.common.data.SoundDefinitionsProvider;
import net.minecraftforge.registries.RegistryObject;

public class Sounds extends SoundDefinitionsProvider {
    public Sounds(PackOutput output, ExistingFileHelper helper) {
        super(output, TemplateMod.MODID, helper);
    }

    public static void init() {
    }

    // public static final RegistryObject<SoundEvent> CUTTER_LOOP = registerSoundEvent("block.cutter.loop");

    public static RegistryObject<SoundEvent> registerSoundEvent(String name) {
        return Registry.SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(resource(name)));
    }

    @Override
    public void registerSounds() {
        // withSubtitle(CUTTER_LOOP, definition().with(sound(resource("cutter_loop"))));
    }


    public void withSubtitle(RegistryObject<SoundEvent> soundEvent, SoundDefinition definition) {
        add(soundEvent, definition.subtitle("subtitles." + TemplateMod.MODID + "." + soundEvent.getId().getPath()));
    }

    public static ResourceLocation resource(String path) {
        return ResourceLocation.tryBuild(TemplateMod.MODID, path);
    }
}