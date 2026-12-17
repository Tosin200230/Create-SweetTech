package com.tosin_prime.sweettechmod.items;

import com.tosin_prime.sweettechmod.sweet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = sweet.MODID)

public class milk_bottle {
    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        ItemStack stack =event.getItemStack();
        Player player = event.getEntity();
        if (stack.is(Items.GLASS_BOTTLE)) {
            if (event.getTarget() instanceof Cow cow && !cow.isBaby()) {
                if (!event.getLevel().isClientSide()) {
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
ItemStack result = new ItemStack(com.tosin_prime.sweettechmod.Items.Milk_bottle);
        if (!player.getInventory().add(result)) {
            player.drop(result, false);
        }
        player.swing(event.getHand(), true);
        }
                }
            }

        }
    }

