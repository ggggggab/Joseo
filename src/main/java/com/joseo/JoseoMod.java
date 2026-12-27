package com.joseo;

import com.mojang.blaze3d.platform.InputConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class JoseoMod implements ClientModInitializer {
    public static boolean lean = false;
    public static boolean faca = false;
    public static boolean rosario = false;
    public static boolean sonidos = false;

    // Jugadores golpeados hace poco y cuándo (en ms)
    private static final Map<Player, Long> golpeados = new HashMap<>();

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("joseo", "general"));
        KeyMapping open = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.joseo.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_J, category));

        AttackEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            // Solo jugadores: mobs y animales se ignoran
            if (level.isClientSide() && entity instanceof Player victim) {
                golpeados.put(victim, System.currentTimeMillis());
            }
            return InteractionResult.PASS;
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.level == null) {
                golpeados.clear();
                return;
            }
            Iterator<Map.Entry<Player, Long>> it = golpeados.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Player, Long> e = it.next();
                if (System.currentTimeMillis() - e.getValue() > 8000 || e.getKey().level() != client.level) {
                    it.remove();
                } else if (e.getKey().isDeadOrDying()) {
                    if (sonidos) {
                        sonarBaja();
                    }
                    it.remove();
                }
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (open.consumeClick()) {
                client.setScreen(new JoseoScreen());
            }
        });
    }

    public static void sonarBaja() {
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(
                SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("joseo", "baja")),
                1.0F, 1.0F));
    }
}
