package net.douft.testmod.item;

import net.douft.testmod.TestMod;
import net.douft.testmod.block.ModBlocks;
import net.douft.testmod.block.custom.MagicBlock;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final ItemGroup MOD_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP, Identifier.of(TestMod.MOD_ID, "mod_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.PINK_GARNET))
                    .displayName(Text.translatable("itemgroup:testmod.mod_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.Raw_PINK_GARNET);
                        entries.add(ModItems.PINK_GARNET);
                        entries.add(ModBlocks.Raw_PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.PINK_GARNET_BLOCK);
                        entries.add(ModBlocks.PINK_GARNET_ORE);
                        entries.add(ModBlocks.PINK_GARNET_DEEPSLATE_ORE);
                        entries.add(ModItems.CHISEL);
                        entries.add(ModItems.CHICKENIFIER);
                        entries.add(ModBlocks.CHICKEN_BLOCK);
                        entries.add(ModItems.CHICKEN_HEART);
                        entries.add(ModBlocks.MAGIC_BLOCK);
                    })



                    .build());


    public static void registerItemGroups(){
        TestMod.LOGGER.info("Reistering Item Groups for" + TestMod.MOD_ID);
    }
}
