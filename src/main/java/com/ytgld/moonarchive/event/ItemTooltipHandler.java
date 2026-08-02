package com.ytgld.moonarchive.event;

import com.ytgld.moonarchive.item.IBlood;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

public class ItemTooltipHandler {

    public static void event(RenderTooltipEvent.Color event){
        ItemStack stack = event.getItemStack();
        if (stack.getItem() instanceof IBlood iBlood) {
            event.setBorderStart(IBlood.color);
            event.setBorderEnd(IBlood.color);
            event.setBackground(Light.ARGB.color(240,20,10,15));
        }
    }
}
