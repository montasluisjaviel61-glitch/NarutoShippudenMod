package com.luisjaviel.naruto;

import com.luisjaviel.naruto.registry.ModCreativeTabs;
import com.luisjaviel.naruto.registry.ModItems;
import com.luisjaviel.naruto.world.ShinobiCommands;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(NarutoShippudenMod.MOD_ID)
public class NarutoShippudenMod {
    public static final String MOD_ID = "narutoshippuden";

    public NarutoShippudenMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        MinecraftForge.EVENT_BUS.addListener(this::registerCommands);
    }

    private void registerCommands(RegisterCommandsEvent event) {
        ShinobiCommands.register(event.getDispatcher());
    }
}
