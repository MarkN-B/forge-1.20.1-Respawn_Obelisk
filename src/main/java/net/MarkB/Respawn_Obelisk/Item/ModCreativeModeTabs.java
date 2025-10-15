package net.MarkB.Respawn_Obelisk.Item;

import net.MarkB.Respawn_Obelisk.Block.ModBlocks;
import net.MarkB.Respawn_Obelisk.Respawn_Obelisk;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Respawn_Obelisk.MOD_ID);

    public static final RegistryObject<CreativeModeTab> RESPAWN_OBELISK = CREATIVE_MODE_TABS.register("respawn_obelisk",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TEST.get()))
                    .title(Component.translatable("creativetab.respawn_obelisk"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.TEST.get());

                        output.accept(ModBlocks.RESPAWN_ANCHOR.get());

                    })
                    .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
