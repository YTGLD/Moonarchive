package com.ytgld.moonarchive.item.curio.head;

import com.ytgld.moonarchive.Handler;
import com.ytgld.moonarchive.item.IBlood;
import com.ytgld.moonarchive.item.InitItems;
import com.ytgld.moonarchive.item.curio.ItemBloodBase;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

import java.util.ArrayList;
import java.util.List;

public class BloodScarf extends ItemBloodBase implements IBlood {
    public BloodScarf(Properties properties) {
        super(properties);
    }
    public static void event(LivingDamageEvent.Pre event){
        if (event.getSource().getEntity() instanceof Player player && event.getEntity() instanceof LivingEntity living) {
            if (Handler.has(player, InitItems.BloodScarf_.asItem())) {
                List<Integer> size = new ArrayList<>();
                Vec3 playerPos = player.position();
                int range = 8;
                List<LivingEntity> livingEntities = player.level().getEntitiesOfClass(LivingEntity.class, new AABB(playerPos.x - range, playerPos.y - range, playerPos.z - range, playerPos.x + range, playerPos.y + range, playerPos.z + range));
                for (LivingEntity livingEntity : livingEntities){
                    if (livingEntity instanceof OwnableEntity) {
                        size.add(1);
                    }
                }
                ItemStack hand =player.getItemInHand(InteractionHand.MAIN_HAND);
                if (size.isEmpty()) {
                    if (hand.is(InitItems.GuanSword_.asItem())) {
                        event.setNewDamage(event.getNewDamage() * 2f);
                    }
                }
            }
        }

        if (event.getSource().getEntity() instanceof LivingEntity living) {
            if (living instanceof OwnableEntity ownableEntity && ownableEntity.getOwner() instanceof Player player){
                if (Handler.has(player, InitItems.BloodScarf_.asItem())) {
                    float damage = 1.35f;
                    event.setNewDamage(event.getNewDamage() * damage);
                }
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("item.moonarchive.blood_scarf.string.1").withStyle(Style.EMPTY.withColor(color)));
        tooltipComponents.add(Component.translatable("item.moonarchive.blood_scarf.string.2").withStyle(Style.EMPTY.withColor(color)));

    }
}
