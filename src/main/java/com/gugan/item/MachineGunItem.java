package com.gugan.item;

import com.gugan.registry.ModItems;
import com.gugan.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/** PKM: 5.0 damage, 3-tick automatic fire, 40 rounds of 7.62x54mmR. */
public class MachineGunItem extends GunItem {
    public MachineGunItem(Item.Properties properties) {
        super(properties,
                new GunStats(5.0F, 3, 64.0D, 1.2F, 40, 3.5F, 1.0F),
                ModItems.AMMO_762X54, ModItems.CASING_762X54,
                ModSounds.MACHINE_GUN_SHOT, ModSounds.MACHINE_GUN_RELOAD,
                50, -0.405F, 0.105F, 0.0F, 0.0F, 0.0F);
    }

    @Override
    public boolean isAutomatic() {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        tooltipComponents.add(Component.translatable("tooltip.gugan.machine_gun.desc")
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC));
    }
}
