package com.lex_eden.fantasy_tavern.items;

import com.github.ysbbbbbb.kaleidoscopetavern.item.CocktailBlockItem;
import com.github.ysbbbbbb.kaleidoscopetavern.item.DrinkBlockItem;
import com.github.ysbbbbbb.kaleidoscopetavern.item.GlasswareBlockItem;
import com.lex_eden.fantasy_tavern.FANTASY_TAVERN;

import com.lex_eden.fantasy_tavern.blocks.DrinkItemblocks;
import com.lex_eden.fantasy_tavern.data.SoundEvents;
import com.lex_eden.fantasy_tavern.data.foods;
import com.lex_eden.fantasy_tavern.items.core.BlindBoxItem;
import com.lex_eden.fantasy_tavern.items.core.DrinkablePotionItem;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class Coreitems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FANTASY_TAVERN.MOD_ID);
    // 唱片注册
    public static final RegistryObject<Item> MUSIC_KID_FESTIVAL =
            ITEMS.register("music_kid_festival",()-> new RecordItem(15, SoundEvents.SOUND_KID_FESTIVAL, (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 309 * 20));
    public static final RegistryObject<Item> MUSIC_BOYS_AND_GIRLS_OF_THE_AGE_OF_SCIENCE =
            ITEMS.register("music_boys_and_girls_of_the_age_of_science",()-> new RecordItem(15, SoundEvents.SOUND_BOYS_AND_GIRLS_OF_THE_AGE_OF_SCIENCE, (new Item.Properties()).stacksTo(1).rarity(Rarity.RARE), 204 * 20));
    public static final RegistryObject<Item> MUSIC_SATSUKI_RIN =
            ITEMS.register("music_satsuki_rin",()-> new RecordItem(15, SoundEvents.SOUND_SATSUKI_RIN, (new Item.Properties()).stacksTo(1).rarity(Rarity.EPIC), 262 * 20));
    // 物品注册
    public static final RegistryObject<Item> WHEET_FLOUR=
            ITEMS.register("wheet_flour",()-> new Item((new Item.Properties())));
    public static final RegistryObject<Item> YEAST =
            ITEMS.register("yeast",()-> new Item((new Item.Properties())));
    public static final RegistryObject<Item> WINE_GLASS=
            ITEMS.register("wine_glass",()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EDEN_BOX=
            ITEMS.register("eden_box",()-> new BlindBoxItem((new Item.Properties())));
    public static final RegistryObject<Item> DISPOSABLE_CUP =
            ITEMS.register("disposable_cup", () -> new GlasswareBlockItem(DrinkItemblocks.DISPOSABLE_CUP.get()));
    // 物品注册-浆果

    // 基础食物注册
    public static final RegistryObject<Item> ENCHANTED_BERRY=
            ITEMS.register("enchanted_berry",()-> (new EnchantedGoldenAppleItem(new Item.Properties().food(foods.ENCHANTED_BERRY).rarity(Rarity.EPIC))));
    public static final RegistryObject<Item> LUCKY_BERRY=
            ITEMS.register("lucky_berry",()-> (new Item(new Item.Properties().food(foods.LUCKY_BERRY).rarity(Rarity.RARE))));
    // 饮品注册-基础底子
    // 基础底子饱食度，统一3，eden_box.json.2f
    public static final RegistryObject<Item> TEQUILA =
            ITEMS.register("tequila",()-> new DrinkablePotionItem(
                    (new Item.Properties()).stacksTo(1),
                    List.of(), 3, 1.2f));

    public static final RegistryObject<Item> WHISKEY =
            ITEMS.register("whiskey",()-> new DrinkablePotionItem(
                    (new Item.Properties()).stacksTo(1),
                    List.of(), 3, 1.2f));

    public static final RegistryObject<Item> BRANDY =
            ITEMS.register("brandy",()-> new DrinkablePotionItem(
                    (new Item.Properties()).stacksTo(1),
                    List.of(), 3, 1.2f));
    // 玛格丽特
    public static final RegistryObject<Item> MARGARET =
            ITEMS.register("margaret",()-> new DrinkablePotionItem(
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.UNCOMMON),
                    List.of(), 5, 7.2f));
    // 曼哈顿
    public static final RegistryObject<Item> MANHATTAN =
            ITEMS.register("manhattan",()-> new DrinkablePotionItem(
                    (new Item.Properties()).stacksTo(1).rarity(Rarity.UNCOMMON),
                    List.of(), 5, 7.2f));

    //古明地恋
    public static final RegistryObject<Item> KOMEIJI_KOISHI =
            ITEMS.register("komeiji_koishi",()-> new CocktailBlockItem(DrinkItemblocks.KOMEIJI_KOISHI.get()));
    //冴月
    public static final RegistryObject<Item> SATSUKI_RIN =
            ITEMS.register("satsuki_rin",()-> new CocktailBlockItem(DrinkItemblocks.SATSUKI_RIN.get()));
    //十六夜
    public static final RegistryObject<Item> SAKUYA =
            ITEMS.register("sakuya",()-> new CocktailBlockItem(DrinkItemblocks.SAKUYA.get()));
    //天子
    public static final RegistryObject<Item> TENSHI =
            ITEMS.register("tenshi",()-> new CocktailBlockItem(DrinkItemblocks.TENSHI.get()));
    //蕾米莉亚
    public static final RegistryObject<Item> REMILIA =
            ITEMS.register("remilia",()-> new CocktailBlockItem(DrinkItemblocks.REMILIA.get()));
    //亡失感情
    public static final RegistryObject<Item> THE_LOST_EMOTION =
            ITEMS.register("the_lost_emotion",()-> new CocktailBlockItem(DrinkItemblocks.THE_LOST_EMOTION.get()));

    //十四夜
    public static final RegistryObject<Item> FOURTEENTH_NIGHT =
            ITEMS.register("fourteenth_night",()-> new DrinkBlockItem(DrinkItemblocks.FOURTEENTH_NIGHT.get()));
    //樱葬
    public static final RegistryObject<Item> YUYUKO =
            ITEMS.register("yuyuko", () -> new DrinkBlockItem(DrinkItemblocks.YUYUKO.get()));
    //竹林月光
    public static final RegistryObject<Item> KAGUYA =
            ITEMS.register("kaguya",()-> new DrinkBlockItem(DrinkItemblocks.KAGUYA.get()));

    //蓬莱人形
    public static final RegistryObject<Item> DOLLS_IN_PSEUDO_PARADISE =
            ITEMS.register("dolls_in_pseudo_paradise",()-> new CocktailBlockItem(DrinkItemblocks.DOLLS_IN_PSEUDO_PARADISE.get()));
    //莲台野夜行
    public static final RegistryObject<Item> GHOSTLY_FIELD_CLUB =
            ITEMS.register("ghostly_field_club",()-> new CocktailBlockItem(DrinkItemblocks.GHOSTLY_FIELD_CLUB.get()));
    //梦违科学世纪
    public static final RegistryObject<Item> CHANGEABILITY_OF_STRANGE_DREAM =
            ITEMS.register("changeability_of_strange_dream",()-> new CocktailBlockItem(DrinkItemblocks.CHANGEABILITY_OF_STRANGE_DREAM.get()));
    //卯酉东海道
    public static final RegistryObject<Item> RETROSPECTIVE_53_MINUTES =
            ITEMS.register("retrospective_53_minutes",()-> new CocktailBlockItem(DrinkItemblocks.RETROSPECTIVE_53_MINUTES.get()));
    //大空魔术
    public static final RegistryObject<Item> MAGICAL_ASTRONOMY =
            ITEMS.register("magical_astronomy",()-> new CocktailBlockItem(DrinkItemblocks.MAGICAL_ASTRONOMY.get()));
    //未知之花 魅知之旅
    public static final RegistryObject<Item> UNKNOWN_FLOWER_MESMERIZING_JOURNEY =
            ITEMS.register("unknown_flower_mesmerizing_journey",()-> new CocktailBlockItem(DrinkItemblocks.UNKNOWN_FLOWER_MESMERIZING_JOURNEY.get()));
    //鸟船遗迹
    public static final RegistryObject<Item> TROJAN_GREEN_ASTEROID =
            ITEMS.register("trojan_green_asteroid",()-> new CocktailBlockItem(DrinkItemblocks.TROJAN_GREEN_ASTEROID.get()));
    //伊奘诺物质
    public static final RegistryObject<Item> NEO_TRADITIONALISM_OF_JAPAN =
            ITEMS.register("neo_traditionalism_of_japan",()-> new CocktailBlockItem(DrinkItemblocks.NEO_TRADITIONALISM_OF_JAPAN.get()));
    //燕石博物志
    public static final RegistryObject<Item> DR_LATENCYS_FREAK_REPORT =
            ITEMS.register("dr_latencys_freak_report",()-> new CocktailBlockItem(DrinkItemblocks.DR_LATENCYS_FREAK_REPORT.get()));
    //旧约酒馆
    public static final RegistryObject<Item> DATELESS_BAR_OLD_ADAM =
            ITEMS.register("dateless_bar_old_adam",()-> new CocktailBlockItem(DrinkItemblocks.DATELESS_BAR_OLD_ADAM.get()));
    //虹色的北斗七星
    public static final RegistryObject<Item> RAINBOW_COLORED_BIG_DIPPER =
            ITEMS.register("rainbow_colored_big_dipper",()-> new CocktailBlockItem(DrinkItemblocks.RAINBOW_COLORED_BIG_DIPPER.get()));
    //七夕坂梦幻能
    public static final RegistryObject<Item> TABOO_JAPAN_DISENTANGLEMENT =
            ITEMS.register("taboo_japan_disentanglement",()-> new CocktailBlockItem(DrinkItemblocks.TABOO_JAPAN_DISENTANGLEMENT.get()));
    //灵长新益菓
    public static final RegistryObject<Item> ARTIFICIAL_UTOPIA_IN_RUINS =
            ITEMS.register("artificial_utopia_in_ruins",()-> new CocktailBlockItem(DrinkItemblocks.ARTIFICIAL_UTOPIA_IN_RUINS.get()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}


