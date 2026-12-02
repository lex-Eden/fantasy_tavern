package com.lex_eden.fantasy_tavern.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.item.CocktailBlockItem;
import com.lex_eden.fantasy_tavern.data.DisposableTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 一次性杯装饮品喝完不返还容器。
 * <p>
 * 本体在 {@code finishUsingItem} 里先扣数量、再调用 {@code returnContainerToEntity} 把空杯
 * 塞进背包（或掉在脚下）。这里在调用点之前拦截：只要物品带一次性标记，就直接返回当前物品，
 * 既不给空杯，也不会在"堆叠还有剩余"的分支里额外塞一个杯子。
 */
@Mixin(CocktailBlockItem.class)
public abstract class CocktailBlockItemMixin {

    @Inject(method = "finishUsingItem",
            at = @At(value = "INVOKE",
                    shift = At.Shift.BEFORE,
                    target = "Lcom/github/ysbbbbbb/kaleidoscopetavern/item/CocktailBlockItem;"
                            + "returnContainerToEntity(Lnet/minecraft/world/item/ItemStack;"
                            + "Lnet/minecraft/world/level/Level;"
                            + "Lnet/minecraft/world/entity/LivingEntity;)"
                            + "Lnet/minecraft/world/item/ItemStack;"),
            cancellable = true)
    private void fantasyTavern$skipContainerForDisposable(ItemStack stack, Level level, LivingEntity entity,
                                                          CallbackInfoReturnable<ItemStack> cir) {
        if (DisposableTags.hasMarker(stack)) {
            // 此时 stack 已经 shrink 过、效果也已结算，直接返回它即可
            cir.setReturnValue(stack);
        }
    }
}
