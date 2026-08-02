package com.ytgld.moonarchive.item;

import com.ytgld.moonarchive.Moonarchive;
import com.ytgld.moonarchive.item.curio.head.BloodScarf;
import com.ytgld.moonarchive.item.tool.GuanSword;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class InitItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Moonarchive.MODID);
    public static final DeferredItem<Item> GuanSword_ = register("guan_sword",
            (resourceLocation)-> new GuanSword(new Item.Properties().stacksTo(1), resourceLocation));
    public static final DeferredItem<Item> BloodScarf_ = register("blood_scarf",
            (resourceLocation)-> new BloodScarf(new Item.Properties().stacksTo(1)));


    public static DeferredItem<Item> register(String name, Function<ResourceLocation, ? extends Item> func) {
        return ITEMS.register(name,func);
    }
}

