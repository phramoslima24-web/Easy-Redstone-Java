package br.com.phramoslima24.easyredstone;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(EasyRedstone.MOD_ID)
public final class EasyRedstone {
    public static final String MOD_ID = "easyredstone";

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final RegistryObject<Block> PROJECT_TABLE = BLOCKS.register(
            "project_table",
            () -> new Block(BlockBehaviour.Properties.of()
                    .setId(BLOCKS.key("project_table"))
                    .mapColor(MapColor.WOOD)
                    .strength(2.5F))
    );

    public static final RegistryObject<Item> PROJECT_TABLE_ITEM = ITEMS.register(
            "project_table",
            () -> new BlockItem(PROJECT_TABLE.get(),
                    new Item.Properties().setId(ITEMS.key("project_table")))
    );

    public static final RegistryObject<CreativeModeTab> CREATIVE_TAB = CREATIVE_TABS.register(
            "easy_redstone",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.easyredstone"))
                    .icon(() -> PROJECT_TABLE_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> output.accept(PROJECT_TABLE_ITEM.get()))
                    .build()
    );

    public EasyRedstone(FMLJavaModLoadingContext context) {
        var modBusGroup = context.getModBusGroup();
        BLOCKS.register(modBusGroup);
        ITEMS.register(modBusGroup);
        CREATIVE_TABS.register(modBusGroup);
    }
}
