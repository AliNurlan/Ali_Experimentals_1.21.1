package net.alinurlanuly.experiments.item;

import net.alinurlanuly.experiments.AliExperimentsMod;
import net.alinurlanuly.experiments.item.custom.SeeStaff;
import net.alinurlanuly.experiments.item.custom.Wand;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.minecraft.world.item.Tiers.IRON;

public class ModTools {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AliExperimentsMod.MOD_ID);

    // We place copper somewhere between stone and iron.
    public static final Tier COPPER_TIER = new SimpleTier(
            // The tag that determines what blocks this tool cannot break. See below for more information.
            BlockTags.INCORRECT_FOR_STONE_TOOL,
            // Determines the level of this tool. Since this is an int, there is no good way to place our tool between stone and iron.
            // NeoForge introduces the TierSortingRegistry to solve this problem, see below for more information. Use a best-effort approximation here.
            // Stone is 1, iron is 2.
            200,
            // Determines the durability of the tier.
            // Stone is 131, iron is 250.
//             200,
            // Determines the mining speed of the tier. Unused by swords.
            // Stone uses 4, iron uses 6.
            18f,
            // Determines the attack damage bonus. Different tools use this differently. For example, swords do (getAttackDamageBonus() + 4) damage.
            // Stone uses 1, iron uses 2, corresponding to 5 and 6 attack damage for swords, respectively; our sword does 5.5 damage now.
            1f,
            // Determines the enchantability of the tier. This represents how good the enchantments on this tool will be.
            // Gold uses 22, we put copper slightly below that.
            15,
            // Determines the repair ingredient of the tier. Use a supplier for lazy initializing.
            () -> Ingredient.of(Tags.Items.INGOTS_COPPER)
    );

    public static final DeferredItem<Item> TIN_PICKAXE = ITEMS.register("tin_pickaxe",
            () -> new PickaxeItem(
                    COPPER_TIER,
                    new Item.Properties()
                            .attributes(
                                    PickaxeItem.createAttributes(
                                            // The tier to use.
                                            COPPER_TIER,
                                            // The type-specific attack damage bonus. 3 for swords, 1.5 for shovels, 1 for pickaxes, varying for axes and hoes.
                                            2,
                                            // The type-specific attack speed modifier. The player has a default attack speed of 4, so to get to the desired
                                            // value of 1.6f, we use -2.4f. -2.4f for swords, -3f for shovels, -2.8f for pickaxes, varying for axes and hoes.
                                            -2.8f
                                            )
                            )
            )
    );

    public static final DeferredItem<Item> WAND = ITEMS.register("wand",
            () -> new Wand(new Item.Properties().durability(32)));

    public static final DeferredItem<Item> SEE_STAFF = ITEMS.register("see_staff",
            () -> new SeeStaff(new Item.Properties().durability(128)));


    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
