package com.atomy.client;

import com.atomy.cheat.SingleplayerCheats;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CheatMenuScreen extends Screen {
    private static final int PANEL_WIDTH = 560;
    private static final int PANEL_HEIGHT = 370;

    public CheatMenuScreen() {
        super(Component.translatable("screen.atomy.cheats.title"));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        int columnWidth = 250;
        int buttonHeight = 22;
        int gap = 4;
        int firstX = left + 20;
        int secondX = left + 290;
        int startY = top + 54;

        SingleplayerCheats.Mode[][] modes = {
                {SingleplayerCheats.Mode.FLIGHT, SingleplayerCheats.Mode.GODMODE},
                {SingleplayerCheats.Mode.SPEED, SingleplayerCheats.Mode.HIGH_JUMP},
                {SingleplayerCheats.Mode.NIGHT_VISION, SingleplayerCheats.Mode.WATER_BREATHING},
                {SingleplayerCheats.Mode.FIRE_RESISTANCE, SingleplayerCheats.Mode.NO_FALL},
                {SingleplayerCheats.Mode.NO_CLIP, SingleplayerCheats.Mode.MOB_ESP},
                {SingleplayerCheats.Mode.AUTO_HEAL, SingleplayerCheats.Mode.HASTE},
                {SingleplayerCheats.Mode.STRENGTH, null}
        };

        for (int row = 0; row < modes.length; row++) {
            for (int col = 0; col < 2; col++) {
                SingleplayerCheats.Mode mode = modes[row][col];
                if (mode == null) continue;
                int x = col == 0 ? firstX : secondX;
                int y = startY + row * (buttonHeight + gap);
                Button button = Button.builder(modeLabel(mode), b -> {
                    SingleplayerCheats.toggle(mode);
                    b.setMessage(modeLabel(mode));
                }).bounds(x, y, columnWidth, buttonHeight).build();
                addRenderableWidget(button);
            }
        }

        int actionY = startY + modes.length * (buttonHeight + gap) + 2;
        SingleplayerCheats.Action[][] actions = {
                {SingleplayerCheats.Action.HEAL, SingleplayerCheats.Action.CREATIVE},
                {SingleplayerCheats.Action.SURVIVAL, SingleplayerCheats.Action.KILL_MOBS},
                {SingleplayerCheats.Action.DAY, SingleplayerCheats.Action.CLEAR_WEATHER},
                {SingleplayerCheats.Action.GIVE_KIT, SingleplayerCheats.Action.TELEPORT_UP}
        };
        for (int row = 0; row < actions.length; row++) {
            for (int col = 0; col < 2; col++) {
                SingleplayerCheats.Action action = actions[row][col];
                int x = col == 0 ? firstX : secondX;
                int y = actionY + row * (buttonHeight + gap);
                addRenderableWidget(Button.builder(actionLabel(action),
                        b -> SingleplayerCheats.runAction(action))
                        .bounds(x, y, columnWidth, buttonHeight).build());
            }
        }

        addRenderableWidget(Button.builder(Component.translatable("gui.done"),
                        b -> onClose())
                .bounds(this.width / 2 - 60, top + PANEL_HEIGHT - 30, 120, 20).build());
    }

    private Component modeLabel(SingleplayerCheats.Mode mode) {
        boolean enabled = SingleplayerCheats.isEnabled(mode);
        return Component.translatable("cheat.atomy." + mode.name().toLowerCase())
                .append(Component.literal(enabled ? "  [ON]" : "  [OFF]"));
    }

    private Component actionLabel(SingleplayerCheats.Action action) {
        return Component.translatable("action.atomy." + action.name().toLowerCase());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, 0xB0101218);
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xFF202632);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 2, 0xFF39B7A5);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, top + 12, 0xFFFFFFFF);
        graphics.drawCenteredString(this.font,
                Component.translatable("screen.atomy.cheats.subtitle"),
                this.width / 2, top + 30, 0xFFB8C2D1);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
