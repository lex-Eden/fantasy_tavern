package com.lex_eden.fantasy_tavern.blocks;

import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.DrinkBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.mixology.CocktailBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.mixology.GlasswareBlock;
import com.lex_eden.fantasy_tavern.FANTASY_TAVERN;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class DrinkItemblocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, FANTASY_TAVERN.MOD_ID);

    //一次性杯子
    public static final RegistryObject<Block> DISPOSABLE_CUP =
            BLOCKS.register("disposable_cup", GlasswareBlock::new);

    //人物志
    public static final RegistryObject<Block> SATSUKI_RIN =
            BLOCKS.register("satsuki_rin", CocktailBlock::new);

    public static final RegistryObject<Block> KOMEIJI_KOISHI =
            BLOCKS.register("komeiji_koishi", CocktailBlock::new);

    public static final RegistryObject<Block> SAKUYA =
            BLOCKS.register("sakuya", CocktailBlock::new);

    public static final RegistryObject<Block> TENSHI =
            BLOCKS.register("tenshi", CocktailBlock::new);

    public static final RegistryObject<Block> REMILIA =
            BLOCKS.register("remilia", CocktailBlock::new);

    public static final RegistryObject<Block> KAGUYA = BLOCKS.register("kaguya", DrinkBlock.create().maxCount(4).shapes(
            Block.box(4, 0, 4, 12, 15, 12),
            Block.box(0, 0, 4, 16, 15, 12),
            Shapes.or(
                    Block.box(0, 0, 8, 16, 15, 16),
                    Block.box(4, 0, 0, 12, 15, 16)
            ),
            Block.box(0, 0, 0, 16, 16, 16)
    ).build());

    public static final RegistryObject<Block> YUYUKO = BLOCKS.register("yuyuko", DrinkBlock.create().maxCount(4).shapes(
            Block.box(4, 0, 4, 12, 15, 12),
            Block.box(0, 0, 4, 16, 15, 12),
            Shapes.or(
                    Block.box(0, 0, 8, 16, 15, 16),
                    Block.box(4, 0, 0, 12, 15, 16)
            ),
            Block.box(0, 0, 0, 16, 16, 16)
    ).build());

    public static final RegistryObject<Block> FOURTEENTH_NIGHT = BLOCKS.register("fourteenth_night", DrinkBlock.create().maxCount(4).shapes(
            Block.box(4, 0, 4, 12, 15, 12),
            Block.box(0, 0, 4, 16, 15, 12),
            Shapes.or(
                    Block.box(0, 0, 8, 16, 15, 16),
                    Block.box(4, 0, 0, 12, 15, 16)
            ),
            Block.box(0, 0, 0, 16, 16, 16)
    ).build());

    //秘封

    public static final RegistryObject<Block> DOLLS_IN_PSEUDO_PARADISE =
            BLOCKS.register("dolls_in_pseudo_paradise", CocktailBlock::new);

    public static final RegistryObject<Block> GHOSTLY_FIELD_CLUB =
            BLOCKS.register("ghostly_field_club", CocktailBlock::new);

    public static final RegistryObject<Block> CHANGEABILITY_OF_STRANGE_DREAM =
            BLOCKS.register("changeability_of_strange_dream", CocktailBlock::new);

    public static final RegistryObject<Block> RETROSPECTIVE_53_MINUTES =
            BLOCKS.register("retrospective_53_minutes", CocktailBlock::new);

    public static final RegistryObject<Block> MAGICAL_ASTRONOMY =
            BLOCKS.register("magical_astronomy", CocktailBlock::new);

    public static final RegistryObject<Block> UNKNOWN_FLOWER_MESMERIZING_JOURNEY =
            BLOCKS.register("unknown_flower_mesmerizing_journey", CocktailBlock::new);

    public static final RegistryObject<Block> TROJAN_GREEN_ASTEROID =
            BLOCKS.register("trojan_green_asteroid", CocktailBlock::new);

    public static final RegistryObject<Block> NEO_TRADITIONALISM_OF_JAPAN =
            BLOCKS.register("neo_traditionalism_of_japan", CocktailBlock::new);

    public static final RegistryObject<Block> DR_LATENCYS_FREAK_REPORT =
            BLOCKS.register("dr_latencys_freak_report", CocktailBlock::new);

    public static final RegistryObject<Block> DATELESS_BAR_OLD_ADAM =
            BLOCKS.register("dateless_bar_old_adam", CocktailBlock::new);

    public static final RegistryObject<Block> RAINBOW_COLORED_BIG_DIPPER =
            BLOCKS.register("rainbow_colored_big_dipper", CocktailBlock::new);

    public static final RegistryObject<Block> TABOO_JAPAN_DISENTANGLEMENT =
            BLOCKS.register("taboo_japan_disentanglement", CocktailBlock::new);

    public static final RegistryObject<Block> ARTIFICIAL_UTOPIA_IN_RUINS =
            BLOCKS.register("artificial_utopia_in_ruins", CocktailBlock::new);

    public static final RegistryObject<Block> THE_LOST_EMOTION =
            BLOCKS.register("the_lost_emotion", CocktailBlock::new);


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
