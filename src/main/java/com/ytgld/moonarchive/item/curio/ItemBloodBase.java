package com.ytgld.moonarchive.item.curio;

import com.ytgld.moonarchive.item.IBlood;
import com.ytgld.moonarchive.item.ItemBase;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;

public class ItemBloodBase extends ItemBase implements IBlood {
    public ItemBloodBase(Properties properties) {
        super(properties);
    }

    @Override
    public Component getName(ItemStack stack) {
        Component component = super.getName(stack);
        MutableComponent co = component.copy();
        co.setStyle(Style.EMPTY.withColor(TextColor.fromRgb(color)));
        return co;
    }
}
