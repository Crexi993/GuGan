package com.gugan.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;
import java.util.function.Supplier;

/** The M1911: a .45 ACP semi-automatic pistol with a 7-round magazine. */
public class M1911Item extends GunItem {
    public M1911Item(Item.Properties properties, Supplier<? extends Item> ammoItem) {
        // 7 damage, 12 ticks between shots, 48 blocks, 1.5x headshot, 7 rounds,
        // 2.0° hip spread, 0.25° aimed spread.
        super(properties, new GunStats(7.0F, 12, 48.0D, 1.5F, 7, 2.0F, 0.25F), ammoItem);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        tooltipComponents.add(Component.translatable("tooltip.gugan.m1911.desc")
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
    }
}
