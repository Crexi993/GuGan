package com.gugan.item;

import com.gugan.registry.ModItems;
import com.gugan.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/** Desert Eagle: 12 damage, 18-tick semi-auto, 7 rounds of .50 AE. */
public class DesertEagleItem extends GunItem {
    public DesertEagleItem(Item.Properties properties) {
        super(properties,
                new GunStats(12.0F, 18, 56.0D, 2.0F, 7, 3.0F, 0.35F),
                ModItems.AMMO_50AE, ModItems.CASING_50AE,
                ModSounds.DEAGLE_SHOT, ModSounds.DEAGLE_RELOAD,
                26, -0.705F, 0.2345F, 1.0F, -0.9833F, 0.0F);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        tooltipComponents.add(Component.translatable("tooltip.gugan.deagle.desc")
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
    }
}
