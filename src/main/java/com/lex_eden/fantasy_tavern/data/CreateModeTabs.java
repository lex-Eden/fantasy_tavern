package com.lex_eden.fantasy_tavern.data;


import com.github.ysbbbbbb.kaleidoscopetavern.init.ModItems;
import com.github.ysbbbbbb.kaleidoscopetavern.item.BottleBlockItem;
import com.lex_eden.fantasy_tavern.blocks.Coreblocks;
import com.lex_eden.fantasy_tavern.FANTASY_TAVERN;
import com.lex_eden.fantasy_tavern.items.Coreitems;
import com.lex_eden.fantasy_tavern.items.RenkoItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CreateModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB,  FANTASY_TAVERN.MOD_ID);

    public static final RegistryObject<CreativeModeTab> FANTASY_TAVERN_TAB =
            CREATIVE_MODE_TABS.register("fantasy_tavern_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Coreitems.ENCHANTED_BERRY.get()))
                    .title(Component.translatable("itemGroup.fantasy_tavern_tab"))
                    .displayItems((parameters, output) -> {
                        // 物品
                        output.accept(Coreitems.ENCHANTED_BERRY.get());
                        output.accept(Coreitems.LUCKY_BERRY.get());
                        output.accept(RenkoItems.HORO_SCOPE.get());
                        output.accept(Coreitems.DISPOSABLE_CUP.get());
                        // 鸡尾酒饮品

                        output.accept(Coreitems.SATSUKI_RIN.get());
                        output.accept(Coreitems.SAKUYA.get());
                        output.accept(BottleBlockItem.getMaxLevelDrink(Coreitems.YUYUKO));
                        output.accept(Coreitems.KAGUYA.get());
                        output.accept(Coreitems.FOURTEENTH_NIGHT.get());
                        output.accept(Coreitems.KOMEIJI_KOISHI.get());
                        output.accept(Coreitems.REMILIA.get());
                        output.accept(Coreitems.TENSHI.get());

                        output.accept(Coreitems.DOLLS_IN_PSEUDO_PARADISE.get());
                        output.accept(Coreitems.GHOSTLY_FIELD_CLUB.get());
                        output.accept(Coreitems.CHANGEABILITY_OF_STRANGE_DREAM.get());
                        output.accept(Coreitems.RETROSPECTIVE_53_MINUTES.get());
                        output.accept(Coreitems.MAGICAL_ASTRONOMY.get());
                        output.accept(Coreitems.UNKNOWN_FLOWER_MESMERIZING_JOURNEY.get());
                        output.accept(Coreitems.TROJAN_GREEN_ASTEROID.get());
                        output.accept(Coreitems.NEO_TRADITIONALISM_OF_JAPAN.get());
                        output.accept(Coreitems.DR_LATENCYS_FREAK_REPORT.get());
                        output.accept(Coreitems.DATELESS_BAR_OLD_ADAM.get());
                        output.accept(Coreitems.RAINBOW_COLORED_BIG_DIPPER.get());
                        output.accept(Coreitems.TABOO_JAPAN_DISENTANGLEMENT.get());
                        output.accept(Coreitems.ARTIFICIAL_UTOPIA_IN_RUINS.get());
                        output.accept(Coreitems.THE_LOST_EMOTION.get());
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> FANTASY_TAVERN_TAB_OTHER =
            CREATIVE_MODE_TABS.register("fantasy_tavern_tab_other", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Coreitems.EDEN_BOX.get()))
                    .title(Component.translatable("itemGroup.fantasy_tavern_tab_other"))
                    .displayItems((parameters, output) -> {
                        //唱片
                        output.accept(Coreitems.MUSIC_KID_FESTIVAL.get());
                        output.accept(Coreitems.MUSIC_BOYS_AND_GIRLS_OF_THE_AGE_OF_SCIENCE.get());
                        //玩偶
                        output.accept(Coreblocks.HYSLER_FUMO.get());
                        output.accept(Coreblocks.HANA_FUMO.get());
                        output.accept(Coreblocks.WATER_FUMO.get());
                        output.accept(Coreblocks.LEX_EDEN_FUMO.get());
                        output.accept(Coreitems.EDEN_BOX.get());
                    })
                    .build());
    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
