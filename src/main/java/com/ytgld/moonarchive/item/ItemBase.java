package com.ytgld.moonarchive.item;

import com.ytgld.moonarchive.Handler;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public class ItemBase extends Item implements ICurioItem {
    public ItemBase(Properties properties) {
        super(properties);
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        if (slotContext.entity() instanceof Player player) {
            return !Handler.has(player, stack.getItem());
        }
        return true;
    }

    public void appendHoverText(ItemStack stack, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {

    }
    @Override
    public final void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        appendHoverText(stack, tooltipComponents, tooltipFlag);
    }


}
