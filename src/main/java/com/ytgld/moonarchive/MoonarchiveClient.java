package com.ytgld.moonarchive;

import com.ytgld.moonarchive.event.ItemTooltipHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;

@Mod(value = Moonarchive.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Moonarchive.MODID, value = Dist.CLIENT)
public class MoonarchiveClient {
    public MoonarchiveClient(ModContainer container) {
//        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void event(RenderTooltipEvent.Color event) {
        ItemTooltipHandler.event(event);
    }
}
