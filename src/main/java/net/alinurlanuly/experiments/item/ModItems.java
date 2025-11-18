package net.alinurlanuly.experiments.item;

import net.alinurlanuly.experiments.AliExperimentsMod;
import net.alinurlanuly.experiments.block.ModBlocks;
import net.alinurlanuly.experiments.item.custom.ShredderBlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AliExperimentsMod.MOD_ID);

//    public static final DeferredItem<Item> TIN_PICKAXE = ITEMS.register("tin_pickaxe",
//            () -> new Item(new Item.Properties()));
    public static final DeferredItem<ShredderBlockItem> SHREDDER_ITEM = ITEMS.register("shredder", () -> new ShredderBlockItem(ModBlocks.SHREDDER.get(), new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
