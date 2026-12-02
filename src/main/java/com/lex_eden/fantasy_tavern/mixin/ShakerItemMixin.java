package com.lex_eden.fantasy_tavern.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.item.ShakerItem;
import com.lex_eden.fantasy_tavern.blocks.DrinkItemblocks;
import com.lex_eden.fantasy_tavern.data.DisposableTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.ItemHandlerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 让雪克杯可以把成品倒进"一次性杯子"。
 * <p>
 * 本体的 {@code ShakerItem#useOn} 只认 {@code kaleidoscope_tavern:empty_glassware}（精确方块身份），
 * 且会把空杯方块替换成鸡尾酒方块。一次性杯没有方块实体来承载"来源"数据，
 * 因此这里改为：杯子被消耗，饮品以<b>物品</b>形式直接交还玩家，并在 ItemStack 上打标记，
 * 喝完后由 {@link CocktailBlockItemMixin} 跳过容器返还。
 * <p>
 * 倒出的饮品与本体倒进空杯得到的是同一个物品（同一 {@code Result}），
 * 效果、名称、模型完全一致，唯一区别是不可见 NBT 标记。
 */
@Mixin(ShakerItem.class)
public abstract class ShakerItemMixin {

    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
    private void fantasyTavern$pourIntoDisposableCup(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        // 只接管"目标是我们的杯子"这一种情况，其余全部交回本体
        if (!state.is(DrinkItemblocks.DISPOSABLE_CUP.get())) {
            return;
        }

        ItemStack shaker = context.getItemInHand();
        // 没有成品时保持本体行为（放置雪克杯），不要吞掉这次点击
        if (!ShakerItem.hasResult(shaker)) {
            return;
        }

        ItemStack drink = ShakerItem.getResult(shaker).copy();
        if (drink.isEmpty()) {
            return;
        }
        DisposableTags.mark(drink);

        if (level.isClientSide()) {
            cir.setReturnValue(InteractionResult.SUCCESS);
            return;
        }

        // 一次性杯被这杯酒取代：直接移除，不掉落任何东西
        level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());

        Player player = context.getPlayer();
        if (player != null) {
            ItemHandlerHelper.giveItemToPlayer(player, drink);
        } else {
            net.minecraft.world.level.block.Block.popResource(level, pos, drink);
        }

        // 清空雪克杯的 Storage / Result，与本体倒完酒的收尾一致
        ShakerItem.removeAll(shaker);

        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(ParticleTypes.EFFECT,
                    pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D,
                    20, 0.1D, 0.1D, 0.1D, 0.5D);
        }
        level.playSound(null, pos, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);

        cir.setReturnValue(InteractionResult.SUCCESS);
    }
}
