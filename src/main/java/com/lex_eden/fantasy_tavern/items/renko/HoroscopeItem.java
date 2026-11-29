package com.lex_eden.fantasy_tavern.items.renko;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;


import javax.annotation.Nullable;
import java.util.List;
import java.util.Locale;

public class HoroscopeItem extends Item {
    public HoroscopeItem(Properties pProperties) {
        super(pProperties);
    }

    private static Component biomeDisplayName(Level pLevel,BlockPos pos){
        return pLevel.getBiome(pos).unwrapKey()
                .map(key -> Component.translatable(
                        "biome." + key.location().getNamespace()
                                + "." + key.location().getPath()))
                .orElse(Component.translatable(
                        "message.fantasy_tavern.unknown_biome"));

    }
    private static Component moonPhaseName(Level plevel){
        int moonPhase = plevel.dimensionType()
                .moonPhase(plevel.getDayTime());
        return Component.translatable(
                "moon_phase.fantasy_tavern." + moonPhase);
    }

    private static String timeText(Level plevel){
        long time = plevel.getDayTime()% 24000L;
        return  String.format(
                Locale.ROOT,
                "%02d:%02d",
                (int) ((time / 1000L + 6L) % 24L),
                (int) ((time % 1000L) * 60L / 1000L)
        );
    }

    private static String playerxy(BlockPos pos){
        return "(" +
                pos.getX() + ", " +
                pos.getY() + ", " +
                pos.getZ() + ")";
    }
    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand hand){
        ItemStack itemstack = pPlayer.getItemInHand(hand);
            if (!pLevel.isClientSide) {

                BlockPos pos = pPlayer.blockPosition();

                if (pLevel.dimension() == Level.OVERWORLD) {
                    Component message = Component.translatable("message.fantasy_tavern.horoscope",
                            biomeDisplayName(pLevel, pos),
                            timeText(pLevel),
                            moonPhaseName(pLevel),
                            playerxy(pos));
                    pPlayer.displayClientMessage(message, false);

                }
                else if (pLevel.dimension() == Level.NETHER){
                    Component nethermessage = Component.translatable(
                            "message.fantasy_tavern.horoscope.innether");
                    pPlayer.displayClientMessage(nethermessage, false);
                }
                else{

                    Component othermessage = Component.translatable(
                            "message.fantasy_tavern.horoscope.inother",
                            biomeDisplayName(pLevel, pos),
                            timeText(pLevel),
                            playerxy(pos));
                    pPlayer.displayClientMessage(othermessage, false);
                    }
                }
        return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
    }
    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
            if (pLevel == null) {
                return;
            }
            Player player = Minecraft.getInstance().player;

            BlockPos pos = player.blockPosition();
            if (pLevel.dimension() == Level.OVERWORLD) {
                if (!Screen.hasShiftDown()){
                    pTooltipComponents.add(Component.translatable("tooltip.renkoitem.horo_scope.in_overwold"));
                } else {
                    pTooltipComponents.add(Component.translatable("message.fantasy_tavern.horoscope",
                            biomeDisplayName(pLevel, pos),
                            timeText(pLevel),
                            moonPhaseName(pLevel),
                            playerxy(pos)));
                }
            } else if (pLevel.dimension() == Level.NETHER) {
                pTooltipComponents.add(Component.translatable("tooltip.renkoitem.horo_scope.in_nether"));
            } else {
                if (!Screen.hasShiftDown()) {
                    pTooltipComponents.add(Component.translatable("tooltip.renkoitem.horo_scope.in_other"));
                }else{
                pTooltipComponents.add(Component.translatable("message.fantasy_tavern.horoscope.inother",
                        biomeDisplayName(pLevel, pos),
                        timeText(pLevel),
                        playerxy(pos)));
                }
            }
        }
    }
