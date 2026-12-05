package com.luisjaviel.naruto.registry;

import com.luisjaviel.naruto.NarutoShippudenMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NarutoShippudenMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SHINOBI_TAB = TABS.register("shinobi_items",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.narutoshippuden"))
                    .icon(() -> new ItemStack(ModItems.KUNAI.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.KUNAI.get());
                        output.accept(ModItems.SHURIKEN.get());
                        output.accept(ModItems.KONOHA_SCROLL.get());
                        output.accept(ModItems.SUNA_SCROLL.get());
                        output.accept(ModItems.KIRI_SCROLL.get());
                        output.accept(ModItems.KUMO_SCROLL.get());
                        output.accept(ModItems.IWA_SCROLL.get());
                    })
                    .build());

    private ModCreativeTabs() {}
}
