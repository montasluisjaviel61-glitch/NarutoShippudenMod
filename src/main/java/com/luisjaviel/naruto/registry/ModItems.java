package com.luisjaviel.naruto.registry;

import com.luisjaviel.naruto.NarutoShippudenMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, NarutoShippudenMod.MOD_ID);

    public static final RegistryObject<Item> KUNAI = ITEMS.register("kunai",
            () -> new Item(new Item.Properties().stacksTo(64)));
    public static final RegistryObject<Item> SHURIKEN = ITEMS.register("shuriken",
            () -> new Item(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> KONOHA_SCROLL = scroll("konoha_scroll");
    public static final RegistryObject<Item> SUNA_SCROLL = scroll("suna_scroll");
    public static final RegistryObject<Item> KIRI_SCROLL = scroll("kiri_scroll");
    public static final RegistryObject<Item> KUMO_SCROLL = scroll("kumo_scroll");
    public static final RegistryObject<Item> IWA_SCROLL = scroll("iwa_scroll");

    private static RegistryObject<Item> scroll(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().stacksTo(1)));
    }

    private ModItems() {}
}
