package net.alinurlanuly.experiments.item;

import net.alinurlanuly.experiments.AliExperimentsMod;
import net.alinurlanuly.experiments.block.ModBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AliExperimentsMod.MOD_ID);

    public static final Supplier<CreativeModeTab> TIN_TOOLS_TAB = CREATIVE_MODE_TAB.register("tin_tools_and_armor_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModTools.TIN_PICKAXE.get()))
                    .title(Component.translatable("creativetab.experiments.tin_tools"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(new ItemStack(ModTools.TIN_PICKAXE.get()));
                        output.accept(new ItemStack(ModTools.WAND.get()));
                        output.accept(new ItemStack(ModTools.SEE_STAFF.get()));
                    }).build());

    public static final Supplier<CreativeModeTab> ALI_BLOCKS_TAB = CREATIVE_MODE_TAB.register("ali_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CRASHER))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(AliExperimentsMod.MOD_ID, "tin_tools_and_armor_tab"))
                    .title(Component.translatable("creativetab.experiments.ali_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(new ItemStack(ModBlocks.CRASHER.get()));
                        output.accept(new ItemStack(ModItems.SHREDDER_ITEM.get()));
                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}