package com.ytgld.moonarchive.item;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public abstract class MoonSwordItem extends SwordItem implements IBlood{
    public MoonSwordItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    public void appendHoverText(ItemStack stack, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {

    }
    @Override
    public final void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        appendHoverText(stack, tooltipComponents, tooltipFlag);
    }

    @Override
    public Component getName(ItemStack stack) {
        Component component = super.getName(stack);
        MutableComponent co = component.copy();
        co.setStyle(Style.EMPTY.withColor(TextColor.fromRgb(color)));
        return co;
    }
}
