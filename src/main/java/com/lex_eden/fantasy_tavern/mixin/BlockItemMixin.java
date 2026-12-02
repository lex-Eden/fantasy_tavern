package com.lex_eden.fantasy_tavern.mixin;

import com.lex_eden.fantasy_tavern.data.DisposableTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 带一次性标记的饮品不允许放置成方块。
 * <p>
 * 拦在 {@link BlockItem#place} 这一层，可以覆盖所有放置入口（潜行右键、其它模组调用等），
 * 而且只对带标记的物品生效，不影响其它方块物品。
 */
@Mixin(BlockItem.class)
public abstract class BlockItemMixin {

    @Inject(method = "place", at = @At("HEAD"), cancellable = true)
    private void fantasyTavern$preventPlacingDisposableDrink(BlockPlaceContext context,
                                                             CallbackInfoReturnable<InteractionResult> cir) {
        if (DisposableTags.hasMarker(context.getItemInHand())) {
            cir.setReturnValue(InteractionResult.FAIL);
        }
    }
}
