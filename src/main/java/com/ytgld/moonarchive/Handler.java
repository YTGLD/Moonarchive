package com.ytgld.moonarchive;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;

import java.util.Optional;

public class Handler {
    public static ItemStack getItemForStack(Item in, Player player){
        Optional<ICuriosItemHandler> optionalICuriosItemHandler = CuriosApi.getCuriosInventory(player);
        if (optionalICuriosItemHandler.isPresent()){
            ICuriosItemHandler curio = optionalICuriosItemHandler.get();
            Optional<SlotResult> optionalSlotResult =  curio.findFirstCurio(in);
            if (optionalSlotResult.isPresent()) {
                ItemStack stack = optionalSlotResult.get().stack();
                if (stack.is(in)) {
                    return stack;
                }
            }
        }
        return ItemStack.EMPTY;
    }
    public static boolean has(Player player,Item in ){
        if (getItemForStack(in, player).isEmpty()) {
            return false;
        }
        return getItemForStack(in,player).is(in);
    }
}
