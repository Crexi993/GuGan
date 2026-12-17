package com.gugan.client;

import com.gugan.GuGan;
import com.gugan.item.GunItem;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;

import java.util.Locale;

/** Local commands for tuning gun ADS offsets without editing code each time. */
@EventBusSubscriber(modid = GuGan.MODID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class AdsTunerCommands {
    private AdsTunerCommands() {
    }

    @SubscribeEvent
    public static void register(RegisterClientCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("ads")
                .executes(AdsTunerCommands::help)
                .then(Commands.literal("on").executes(AdsTunerCommands::on))
                .then(Commands.literal("off").executes(AdsTunerCommands::off))
                .then(Commands.literal("left")
                        .executes(ctx -> step(ctx, -1.0F, 0.0F))
                        .then(Commands.argument("steps", FloatArgumentType.floatArg(0.0F, 1000.0F))
                                .executes(ctx -> step(ctx, -1.0F, 0.0F))))
                .then(Commands.literal("right")
                        .executes(ctx -> step(ctx, 1.0F, 0.0F))
                        .then(Commands.argument("steps", FloatArgumentType.floatArg(0.0F, 1000.0F))
                                .executes(ctx -> step(ctx, 1.0F, 0.0F))))
                .then(Commands.literal("up")
                        .executes(ctx -> step(ctx, 0.0F, 1.0F))
                        .then(Commands.argument("steps", FloatArgumentType.floatArg(0.0F, 1000.0F))
                                .executes(ctx -> step(ctx, 0.0F, 1.0F))))
                .then(Commands.literal("down")
                        .executes(ctx -> step(ctx, 0.0F, -1.0F))
                        .then(Commands.argument("steps", FloatArgumentType.floatArg(0.0F, 1000.0F))
                                .executes(ctx -> step(ctx, 0.0F, -1.0F))))
                .then(Commands.literal("y")
                        .then(Commands.argument("value", FloatArgumentType.floatArg(-100.0F, 100.0F))
                                .executes(AdsTunerCommands::setY)))
                .then(Commands.literal("dy")
                        .then(Commands.argument("delta", FloatArgumentType.floatArg(-100.0F, 100.0F))
                                .executes(AdsTunerCommands::moveY)))
                .then(Commands.literal("move")
                        .then(Commands.argument("dx", FloatArgumentType.floatArg(-100.0F, 100.0F))
                                .then(Commands.argument("dy", FloatArgumentType.floatArg(-100.0F, 100.0F))
                                        .executes(AdsTunerCommands::move))))
                .then(Commands.literal("set")
                        .then(Commands.argument("x", FloatArgumentType.floatArg(-100.0F, 100.0F))
                                .then(Commands.argument("y", FloatArgumentType.floatArg(-100.0F, 100.0F))
                                        .executes(AdsTunerCommands::set))))
                .then(Commands.literal("rot")
                        .then(Commands.argument("pitch", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                .then(Commands.argument("yaw", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                        .then(Commands.argument("roll", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                                .executes(AdsTunerCommands::rot)))))
                .then(Commands.literal("rmove")
                        .then(Commands.argument("dpitch", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                .then(Commands.argument("dyaw", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                        .then(Commands.argument("droll", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                                .executes(AdsTunerCommands::rmove)))))
                .then(Commands.literal("pitch")
                        .then(Commands.argument("degrees", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                .executes(ctx -> oneRot(ctx, 0))))
                .then(Commands.literal("yaw")
                        .then(Commands.argument("degrees", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                .executes(ctx -> oneRot(ctx, 1))))
                .then(Commands.literal("roll")
                        .then(Commands.argument("degrees", FloatArgumentType.floatArg(-180.0F, 180.0F))
                                .executes(ctx -> oneRot(ctx, 2))))
                .then(Commands.literal("undo").executes(AdsTunerCommands::undo))
                .then(Commands.literal("reset").executes(AdsTunerCommands::reset))
                .then(Commands.literal("where").executes(AdsTunerCommands::where))
                .then(Commands.literal("copy").executes(AdsTunerCommands::copy)));
    }

    private static void send(String text) {
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            player.displayClientMessage(Component.literal(text), false);
        }
    }

    private static ItemStack heldGun() {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = player.getMainHandItem();
        return stack.getItem() instanceof GunItem ? stack : ItemStack.EMPTY;
    }

    private static int on(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.enable(gun);
        send("ADS-режим включён: " + status());
        return 1;
    }

    private static int off(CommandContext<CommandSourceStack> context) {
        AdsTuner.disable();
        send("ADS-режим выключен.");
        return 1;
    }

    private static int step(CommandContext<CommandSourceStack> context, float sx, float sy) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        float steps = 1.0F;
        try {
            steps = FloatArgumentType.getFloat(context, "steps");
        } catch (IllegalArgumentException ignored) {
        }
        AdsTuner.move(sx * steps * 0.01F, sy * steps * 0.01F);
        send(status());
        return 1;
    }

    private static int move(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        AdsTuner.move(FloatArgumentType.getFloat(context, "dx"), FloatArgumentType.getFloat(context, "dy"));
        send(status());
        return 1;
    }

    private static int setY(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        AdsTuner.set(AdsTuner.x(), FloatArgumentType.getFloat(context, "value"));
        send(status());
        return 1;
    }

    private static int moveY(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        AdsTuner.move(0.0F, FloatArgumentType.getFloat(context, "delta"));
        send(status());
        return 1;
    }

    private static int set(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        AdsTuner.set(FloatArgumentType.getFloat(context, "x"), FloatArgumentType.getFloat(context, "y"));
        send(status());
        return 1;
    }

    private static int rot(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        AdsTuner.setRotation(FloatArgumentType.getFloat(context, "pitch"),
                FloatArgumentType.getFloat(context, "yaw"),
                FloatArgumentType.getFloat(context, "roll"));
        send(status());
        return 1;
    }

    private static int rmove(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        AdsTuner.moveRotation(FloatArgumentType.getFloat(context, "dpitch"),
                FloatArgumentType.getFloat(context, "dyaw"),
                FloatArgumentType.getFloat(context, "droll"));
        send(status());
        return 1;
    }

    private static int oneRot(CommandContext<CommandSourceStack> context, int axis) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        float degrees = FloatArgumentType.getFloat(context, "degrees");
        float pitch = AdsTuner.pitch();
        float yaw = AdsTuner.yaw();
        float roll = AdsTuner.roll();
        if (axis == 0) pitch = degrees;
        if (axis == 1) yaw = degrees;
        if (axis == 2) roll = degrees;
        AdsTuner.setRotation(pitch, yaw, roll);
        send(status());
        return 1;
    }

    private static int where(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (stack.getItem() instanceof GunItem gun) {
            AdsTuner.ensureGun(gun);
        }
        String state = AdsTuner.isEnabled() ? "ON" : "OFF";
        send("ADS " + state + " " + status());
        return 1;
    }

    private static int undo(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (stack.getItem() instanceof GunItem gun) {
            AdsTuner.ensureGun(gun);
        }
        if (!AdsTuner.undo()) {
            send("Отменять нечего.");
            return 0;
        }
        send("Отменено. " + status());
        return 1;
    }

    private static int reset(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (!(stack.getItem() instanceof GunItem gun)) {
            send("Возьми оружие в основную руку.");
            return 0;
        }
        AdsTuner.ensureGun(gun);
        AdsTuner.reset();
        send("Сброшено к базовым значениям. " + status());
        return 1;
    }

    private static int copy(CommandContext<CommandSourceStack> context) {
        ItemStack stack = heldGun();
        if (stack.getItem() instanceof GunItem gun) {
            AdsTuner.ensureGun(gun);
        }
        String text = AdsTuner.gunId() + " adsX=" + fmt(AdsTuner.x()) + " adsY=" + fmt(AdsTuner.y())
                + " adsPitch=" + fmt(AdsTuner.pitch()) + " adsYaw=" + fmt(AdsTuner.yaw())
                + " adsRoll=" + fmt(AdsTuner.roll());
        Minecraft.getInstance().keyboardHandler.setClipboard(text);
        Component clickable = Component.literal(text).withStyle(style -> style
                .withClickEvent(new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD, text))
                .withColor(ChatFormatting.GOLD));
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            player.displayClientMessage(clickable, false);
        }
        return 1;
    }

    private static int help(CommandContext<CommandSourceStack> context) {
        send("/ads on|off — постоянный ADS без удержания ПКМ");
        send("/ads left|right|up|down [шаги] — шаг = 0.01 ADS-единицы");
        send("/ads y <значение> — задать Y; /ads dy <дельта> — сдвинуть Y вверх/вниз");
        send("/ads move <dx> <dy> — сдвиг в ADS-единицах; /ads set <x> <y> — абсолют");
        send("/ads rot <pitch> <yaw> <roll> — поворот в градусах; /ads pitch|yaw|roll <градусы>");
        send("/ads rmove <dpitch> <dyaw> <droll> — довернуть; /ads undo — отменить шаг");
        send("/ads reset — вернуть базовые значения; /ads copy — копировать всё");
        return 1;
    }

    private static String status() {
        return AdsTuner.gunId() + " X=" + fmt(AdsTuner.x()) + " Y=" + fmt(AdsTuner.y())
                + " P=" + fmt(AdsTuner.pitch()) + " Yw=" + fmt(AdsTuner.yaw())
                + " R=" + fmt(AdsTuner.roll());
    }

    private static String fmt(float value) {
        return String.format(Locale.ROOT, "%.4f", value);
    }
}
