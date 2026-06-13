package th.in.tamkungz.cheftworkbench.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import th.in.tamkungz.cheftworkbench.ChefWorkbenchForge;
import th.in.tamkungz.cheftworkbench.block.StoveBlock;

public final class ModRegistry {
    private static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ChefWorkbenchForge.MOD_ID);
    private static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ChefWorkbenchForge.MOD_ID);
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ChefWorkbenchForge.MOD_ID);

    public static final RegistryObject<Block> STOVE = BLOCKS.register(
            "stove",
            () -> new StoveBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)
                    .strength(3.5F)
                    .lightLevel(state -> state.getValue(StoveBlock.LIT) ? 13 : 0)
                    .requiresCorrectToolForDrops())
    );

    public static final RegistryObject<Item> STOVE_ITEM = ITEMS.register(
            "stove",
            () -> new BlockItem(STOVE.get(), new Item.Properties())
    );

    public static final RegistryObject<CreativeModeTab> CHEF_WORKBENCH_TAB = TABS.register(
            "chef_workbench_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.cheftworkbench.creative_tab"))
                    .icon(() -> new ItemStack(STOVE_ITEM.get()))
                    .displayItems((parameters, output) -> output.accept(STOVE_ITEM.get()))
                    .build()
    );

    private ModRegistry() {
    }

    public static void register(IEventBus modBus) {
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}
