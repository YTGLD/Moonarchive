package com.ytgld.moonarchive;

import com.ytgld.moonarchive.event.MainEvent;
import com.ytgld.moonarchive.item.InitItems;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.NeoForgeMod;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(Moonarchive.MODID)
public class Moonarchive {
    public static final String MODID = "moonarchive";
    public static final Logger LOGGER = LogUtils.getLogger();
    public Moonarchive(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(new MainEvent());


        InitItems.ITEMS.register(modEventBus);
    }
}
