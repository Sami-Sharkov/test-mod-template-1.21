package net.douft.testmod.item;

import net.douft.testmod.TestMod;
import net.douft.testmod.item.custom.ChickenifierItem;
import net.douft.testmod.item.custom.ChiselItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {


    public static final Item CHICKEN_HEART = registerItem("chicken_heart", new Item(new Item.Settings()));


    public static final Item CHICKENIFIER = registerItem("chickenifier",
            new ChickenifierItem(new Item.Settings()
                    .maxDamage(64)
                    .rarity(Rarity.UNCOMMON)
            ));

    public static final Item CHISEL = registerItem("chisel", new ChiselItem(new Item.Settings().maxDamage(32)));

    public static final Item PINK_GARNET = registerItem("pink_garnet", new Item(new Item.Settings()));
    public static final Item Raw_PINK_GARNET = registerItem("raw_pink_garnet", new Item(new Item.Settings()));

    public static Item registerItem(String name, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(TestMod.MOD_ID, name), item);
    }



    public static void registerModItems(){
        TestMod.LOGGER.info("Reistering Mod Items for" + TestMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(PINK_GARNET);
            entries.add(Raw_PINK_GARNET);
        });
    }



}
