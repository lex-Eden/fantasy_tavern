package com.lex_eden.fantasy_tavern;

import com.github.ysbbbbbb.kaleidoscopetavern.item.BottleBlockItem;
import com.lex_eden.fantasy_tavern.blocks.DrinkItemblocks;
import com.lex_eden.fantasy_tavern.blocks.Coreblocks;
import com.lex_eden.fantasy_tavern.data.*;
import com.lex_eden.fantasy_tavern.effect.ModEffects;
import com.lex_eden.fantasy_tavern.items.Coreitems;
import com.lex_eden.fantasy_tavern.items.RenkoItems;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;

@Mod(FANTASY_TAVERN.MOD_ID)
public class FANTASY_TAVERN
{
    public static final String MOD_ID = "fantasy_tavern";
    private static final Logger LOGGER = LogUtils.getLogger();

    public FANTASY_TAVERN(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::commonSetup);
        Coreitems.register(modEventBus);
        RenkoItems.register(modEventBus);
        CreateModeTabs.register(modEventBus);
        MinecraftForge.EVENT_BUS.register(this);
        DrinkItemblocks.register(modEventBus);
        Coreblocks.register(modEventBus);
        SoundEvents.register(modEventBus);
        ModEffects.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.logDirtBlock)
            LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT));

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);

        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTabKey() == CreateModeTabs.FANTASY_TAVERN_TAB.getKey()){
            // 物品
            event.accept(Coreitems.ENCHANTED_BERRY);
            event.accept(Coreitems.LUCKY_BERRY);
            event.accept(Coreitems.DISPOSABLE_CUP);
            // 饮品
            event.accept(Coreitems.KOMEIJI_KOISHI);
            event.accept(Coreitems.DOLLS_IN_PSEUDO_PARADISE);
            event.accept(Coreitems.GHOSTLY_FIELD_CLUB);
            event.accept(Coreitems.CHANGEABILITY_OF_STRANGE_DREAM);
            event.accept(Coreitems.RETROSPECTIVE_53_MINUTES);
            event.accept(Coreitems.MAGICAL_ASTRONOMY);
            event.accept(Coreitems.UNKNOWN_FLOWER_MESMERIZING_JOURNEY);
            event.accept(Coreitems.TROJAN_GREEN_ASTEROID);
            event.accept(Coreitems.NEO_TRADITIONALISM_OF_JAPAN);
            event.accept(Coreitems.DR_LATENCYS_FREAK_REPORT);
            event.accept(Coreitems.DATELESS_BAR_OLD_ADAM);
            event.accept(Coreitems.RAINBOW_COLORED_BIG_DIPPER);
            event.accept(Coreitems.TABOO_JAPAN_DISENTANGLEMENT);
            event.accept(Coreitems.ARTIFICIAL_UTOPIA_IN_RUINS);
            event.accept(Coreitems.THE_LOST_EMOTION);
            event.accept(Coreitems.SATSUKI_RIN);
            event.accept(Coreitems.SAKUYA);
            event.accept(BottleBlockItem.getMaxLevelDrink(Coreitems.YUYUKO));
            event.accept(Coreitems.KAGUYA);
            event.accept(Coreitems.FOURTEENTH_NIGHT);
            event.accept(Coreitems.TENSHI);
            event.accept(Coreitems.REMILIA);
            event.accept(RenkoItems.HORO_SCOPE);
        }
        {
            if (event.getTabKey() == CreateModeTabs.FANTASY_TAVERN_TAB_OTHER.getKey()){
                // 唱片
                event.accept(Coreitems.MUSIC_KID_FESTIVAL);
                event.accept(Coreitems.MUSIC_BOYS_AND_GIRLS_OF_THE_AGE_OF_SCIENCE);
                // fumo
                event.accept(Coreblocks.LEX_EDEN_FUMO);
                event.accept(Coreblocks.HYSLER_FUMO);
                event.accept(Coreblocks.HANA_FUMO);
                event.accept(Coreblocks.WATER_FUMO);
                event.accept(Coreitems.EDEN_BOX);
            }
        }
    }



    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        LOGGER.info("HELLO from server starting");
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
}
