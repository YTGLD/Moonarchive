package com.ytgld.moonarchive.item.tool;

import com.ytgld.moonarchive.item.IBlood;
import com.ytgld.moonarchive.item.InitItems;
import com.ytgld.moonarchive.item.MoonSwordItem;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.SimpleTier;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

import java.util.ArrayList;
import java.util.List;

public class GuanSword extends MoonSwordItem  {
    public GuanSword(Properties properties,ResourceLocation resourceLocation) {
        super(new SimpleTier(BlockTags.INCORRECT_FOR_IRON_TOOL,1500,5.0F,7,10,() -> Ingredient.of(Blocks.COPPER_BLOCK.asItem())),
                properties.attributes(SwordItem.createAttributes(Tiers.STONE, 13, -2.4F)
                        .withModifierAdded(Attributes.ENTITY_INTERACTION_RANGE,
                                new AttributeModifier(resourceLocation,2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)));
    }

    public static void event(LivingDamageEvent.Pre event){
        if (event.getSource().getEntity() instanceof Player player && event.getEntity() instanceof LivingEntity entity) {
            ItemStack hand =player.getItemInHand(InteractionHand.MAIN_HAND);
            if (hand.is(InitItems.GuanSword_.asItem())) {
                float damageMax = 1;
                float oneAdd = 0.2f;
                Vec3 playerPos = player.position();
                int range = 10;
                List<LivingEntity> livingEntities = player.level().getEntitiesOfClass(LivingEntity.class, new AABB(playerPos.x - range, playerPos.y - range, playerPos.z - range, playerPos.x + range, playerPos.y + range, playerPos.z + range));
                List<Integer> integers = new ArrayList<>();
                for (LivingEntity livingEntity : livingEntities){
                   if (livingEntity instanceof OwnableEntity ownableEntity) {
                       if (ownableEntity.getOwner() instanceof Player ownerPlayer && ownerPlayer.is(player)) {
                           integers.add(1);
                           if (livingEntity instanceof Mob mob && !mob.is(entity)) {
                               mob.setTarget(entity);
                           }
                       }
                   }
                }
                float damage = 0;
                for (int ignored : integers) {
                    damage += oneAdd;
                    if (damage > damageMax) {
                        damage = damageMax;
                    }
                }
                event.setNewDamage(event.getNewDamage() * (1 + damage));
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, tooltipComponents, tooltipFlag);
        tooltipComponents.add(Component.translatable("item.moonarchive.guan_sword.string.1").withStyle(Style.EMPTY.withColor(color)));
        tooltipComponents.add(Component.translatable("item.moonarchive.guan_sword.string.2").withStyle(Style.EMPTY.withColor(color)));
    }
}

