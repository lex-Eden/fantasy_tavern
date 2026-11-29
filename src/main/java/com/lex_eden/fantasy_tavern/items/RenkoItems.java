package com.lex_eden.fantasy_tavern.items;

import com.lex_eden.fantasy_tavern.FANTASY_TAVERN;
import com.lex_eden.fantasy_tavern.items.core.BlindBoxItem;
import com.lex_eden.fantasy_tavern.items.renko.HoroscopeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class RenkoItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FANTASY_TAVERN.MOD_ID);
    public static final RegistryObject<Item> HORO_SCOPE =
            ITEMS.register("horo_scope",()-> new HoroscopeItem(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
