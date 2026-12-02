package com.lex_eden.fantasy_tavern.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

/**
 * 一次性杯装饮品的标记。
 * <p>
 * 带此 NBT 的饮品：
 * <ul>
 *     <li>喝完后不返还空杯（{@code IHasContainer#returnContainerToEntity} 被跳过）</li>
 *     <li>不能放置成方块（{@code BlockItem#place} 直接失败）</li>
 * </ul>
 * 标记只存在于 ItemStack 上，不会出现在工具提示里，也不影响堆叠以外的任何表现。
 */
public final class DisposableTags {
    /** 标记键；值为 true 表示"这杯来自一次性杯"。 */
    public static final String NO_CONTAINER = "fantasy_tavern:no_container";

    private DisposableTags() {
    }

    /** 给饮品打上"一次性"标记。 */
    public static void mark(ItemStack stack) {
        if (stack.isEmpty()) {
            return;
        }
        stack.getOrCreateTag().putBoolean(NO_CONTAINER, true);
    }

    /**
     * 判断饮品是否带"一次性"标记。
     */
    public static boolean hasMarker(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && tag.getBoolean(NO_CONTAINER);
    }
}
