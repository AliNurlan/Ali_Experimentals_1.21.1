package net.alinurlanuly.experiments.block.entity;

import net.alinurlanuly.experiments.AliExperimentsMod;
import net.alinurlanuly.experiments.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, AliExperimentsMod.MOD_ID);

    public static final Supplier<BlockEntityType<ShredderBlockEntity>> SHREDDER_BE =
            BLOCK_ENTITIES.register("shredder_be", () -> BlockEntityType.Builder.of(
                    ShredderBlockEntity::new, ModBlocks.SHREDDER.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
