package com.joseo;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class JoseoScreen extends Screen {
    public JoseoScreen() {
        super(Component.literal("MODO JOSEO"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height / 2 - 24;

        addRenderableWidget(Button.builder(label("Modo lean", JoseoMod.lean), button -> {
            JoseoMod.lean = !JoseoMod.lean;
            button.setMessage(label("Modo lean", JoseoMod.lean));
            // Redibuja el mundo para que cambie el agua
            minecraft.levelRenderer.allChanged();
        }).bounds(x, y, 200, 20).build());

        addRenderableWidget(Button.builder(label("Modo faca", JoseoMod.faca), button -> {
            JoseoMod.faca = !JoseoMod.faca;
            button.setMessage(label("Modo faca", JoseoMod.faca));
        }).bounds(x, y + 24, 200, 20).build());

        addRenderableWidget(Button.builder(label("Modo rosario", JoseoMod.rosario), button -> {
            JoseoMod.rosario = !JoseoMod.rosario;
            button.setMessage(label("Modo rosario", JoseoMod.rosario));
        }).bounds(x, y + 48, 200, 20).build());

        addRenderableWidget(Button.builder(label("Sonidos de baja", JoseoMod.sonidos), button -> {
            JoseoMod.sonidos = !JoseoMod.sonidos;
            button.setMessage(label("Sonidos de baja", JoseoMod.sonidos));
        }).bounds(x, y + 72, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Probar sonido"), button -> {
            JoseoMod.sonarBaja();
        }).bounds(x, y + 96, 200, 20).build());
    }

    private static Component label(String name, boolean on) {
        return Component.literal(name + ": " + (on ? "ACTIVADO" : "apagado"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 48, 0xFFFFFFFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
