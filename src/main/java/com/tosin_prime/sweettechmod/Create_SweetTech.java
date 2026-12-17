package com.tosin_prime.sweettechmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class Create_SweetTech {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, sweet.MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SweetTech_tab =
            CREATIVE_MODE_TABS.register("sweettech_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.sweettech"))
                    .icon(() -> new ItemStack(Items.Caramel_drink.get()))
                    .displayItems((parameters, output) -> {
                        Items.Items.getEntries().forEach(item -> {
                            if (DEBUG.DebugMode || !item.getId().getPath().startsWith("incomplete_")) {
                                output.accept(item.get().getDefaultInstance());
                            }
                        });
                        sweet.REGISTRATE.getAll(Registries.ITEM).forEach(item -> output.accept(item.get().getDefaultInstance()));
                    })
                    .build()
            );
    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
