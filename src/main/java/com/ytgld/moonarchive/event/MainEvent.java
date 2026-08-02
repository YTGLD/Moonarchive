package com.ytgld.moonarchive.event;

import com.ytgld.moonarchive.item.curio.head.BloodScarf;
import com.ytgld.moonarchive.item.tool.GuanSword;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

public class MainEvent {
    @SubscribeEvent
    public void event(LivingDamageEvent.Pre event){
        GuanSword.event(event);
        BloodScarf.event(event);
    }
}
