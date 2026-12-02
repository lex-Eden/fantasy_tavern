package com.lex_eden.fantasy_tavern.items;

import com.lex_eden.fantasy_tavern.FANTASY_TAVERN;
import com.lex_eden.fantasy_tavern.items.renko.HoroscopeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class SatsukiItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FANTASY_TAVERN.MOD_ID);

    public static final RegistryObject<Item> SATSUKI_SPELL_CARD_BROKEN =
            ITEMS.register("satsuki_spell_card_broken",()-> new HoroscopeItem(new Item.Properties()));

    public static final RegistryObject<Item> SATSUKI_PLAYER_BROKEN =
            ITEMS.register("satsuki_palyer_broken",()-> new HoroscopeItem(new Item.Properties()));

    public static final RegistryObject<Item> WIND_BOTTLE =
            ITEMS.register("wind_bottle",()-> new HoroscopeItem(new Item.Properties()));

    public static final RegistryObject<Item> WIND_SPELL_CARD =
            ITEMS.register("wind_spell_card",()-> new HoroscopeItem(new Item.Properties()));

    public static final RegistryObject<Item> FOLWER_SPELL_CARD =
            ITEMS.register("folwer_spell_card",()-> new HoroscopeItem(new Item.Properties()));

    public static final RegistryObject<Item> WIND_FOLWER_SPELL_CARD =
            ITEMS.register("wind_folwer_spell_card",()-> new HoroscopeItem(new Item.Properties()));

    public static final RegistryObject<Item> END_SPELL_CARD =
            ITEMS.register("end_spell_card",()-> new HoroscopeItem(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
