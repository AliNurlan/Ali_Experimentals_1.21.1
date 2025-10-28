package net.alinurlanuly.experiments;


//from GeckoLib
import net.alinurlanuly.experiments.block.entity.client.ShredderBlockRenderer;
import net.alinurlanuly.experiments.block.entity.ModBlockEntities;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import java.util.function.BiConsumer;




//// This class will not load on dedicated servers. Accessing client side code from here is safe.
//@Mod(value = AliExperimentsMod.MOD_ID, dist = Dist.CLIENT)
//// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
//@EventBusSubscriber(modid = AliExperimentsMod.MOD_ID, value = Dist.CLIENT)
//public class ExampleModClient {
//    public ExampleModClient(ModContainer container) {
//        // Allows NeoForge to create a config screen for this mod's configs.
//        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
//        // Do not forget to add translations for your config options to the en_us.json file.
//        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
//    }
//
//    @SubscribeEvent
//    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
//        event.registerBlockEntityRenderer(event::registerEntityRenderer, event::registerBlockEntityRenderer);
//        blockEntityRenderers.accept(BlockEntityRegistry.GECKO_HABITAT.get(), context -> new GeckoHabitatBlockRenderer());
//    }
//
//    @SubscribeEvent
//    static void onClientSetup(FMLClientSetupEvent event) {
//        // Some client setup code
//        AliExperimentsMod.LOGGER.info("HELLO FROM CLIENT SETUP");
//        AliExperimentsMod.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
//    }
//}



// Old, deprecated imports
// import net.neoforged.fml.common.EventBusSubscriber;

// New, correct import
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.fml.common.EventBusSubscriber;

//@EventBusSubscriber(modid = AliExperimentsMod.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
//@EventBusSubscriber(modid = AliExperimentsMod.MOD_ID)
public final class ExampleModClient {

}