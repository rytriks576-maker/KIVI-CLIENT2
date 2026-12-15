package com.kivi.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.List;

public final class KiviScreen extends Screen {
    private static final List<String> CATEGORIES =
            List.of("Combat", "Movement", "Render", "Player", "Misc");
    private static final List<List<String>> MODULES = List.of(
            List.of("Hit Counter", "CPS Counter", "Crosshair", "Hit Sound", "Damage Indicator", "Combat HUD"),
            List.of("Sprint Assist", "Toggle Sneak", "Zoom", "Freelook", "Motion Blur"),
            List.of("Full Bright", "Item Physics", "Custom Particles", "Weather Visuals", "Time Visuals", "Custom Crosshair", "Armor HUD"),
            List.of("Coordinates", "FPS Counter", "Ping Display", "Keystrokes", "Armor Status", "Held Item HUD"),
            List.of("Theme Manager", "Module Search", "Config Manager", "Notifications", "HUD Editor", "Cinematic Mode")
    );
    private static final String[] THEMES = {"AQUA", "PURPLE", "RED", "BLUE", "GREEN"};
    private static int theme = 0;
    private static final boolean[][] enabled = new boolean[5][];
    private static final int[] ACCENTS = {0xFF75D9D0, 0xFFB58CFF, 0xFFFF7777, 0xFF75AFFF, 0xFF7DE0A0};

    static {
        for (int i = 0; i < MODULES.size(); i++) enabled[i] = new boolean[MODULES.get(i).size()];
    }

    public KiviScreen() { super(Text.literal("KIVI CLIENT")); }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int panelW = 166, gap = 8, total = panelW * 5 + gap * 4;
        int left = (width - total) / 2, top = Math.max(26, (height - 310) / 2);
        int accent = ACCENTS[theme];
        ctx.drawCenteredTextWithShadow(textRenderer, "K I V I   C L I E N T", width / 2, top - 18, accent);
        for (int c = 0; c < 5; c++) {
            int x = left + c * (panelW + gap);
            ctx.fill(x, top, x + panelW, top + 286, 0xE8171D22);
            ctx.fill(x, top, x + panelW, top + 2, accent);
            ctx.drawTextWithShadow(textRenderer, CATEGORIES.get(c), x + 10, top + 10, 0xFFFFFFFF);
            for (int m = 0; m < MODULES.get(c).size(); m++) {
                int y = top + 34 + m * 34;
                boolean on = enabled[c][m];
                ctx.drawText(textRenderer, MODULES.get(c).get(m), x + 10, y + 5, on ? 0xFFFFFFFF : 0xFFB5BEC4, false);
                int color = on ? accent : 0xFF465158;
                ctx.fill(x + panelW - 29, y + 3, x + panelW - 10, y + 16, color);
                ctx.fill(x + (on ? panelW - 20 : panelW - 29), y + 4,
                        x + (on ? panelW - 10 : panelW - 20), y + 15, 0xFFF2F5F5);
            }
        }
        ctx.fill(width / 2 - 100, top + 296, width / 2 + 100, top + 319, 0xE8171D22);
        ctx.drawCenteredTextWithShadow(textRenderer, "THEME: " + THEMES[theme] + "  (CLICK TO CHANGE)", width / 2, top + 304, accent);
        ctx.drawCenteredTextWithShadow(textRenderer, "RIGHT SHIFT  •  KIVI CLIENT 0.1.0", width / 2, top + 326, 0xFFB8C6CC);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int panelW = 166, gap = 8, total = panelW * 5 + gap * 4;
        int left = (width - total) / 2, top = Math.max(26, (height - 310) / 2);
        if (mouseY >= top + 296 && mouseY <= top + 319) {
            theme = (theme + 1) % THEMES.length;
            return true;
        }
        for (int c = 0; c < 5; c++) {
            int x = left + c * (panelW + gap);
            if (mouseX < x || mouseX > x + panelW) continue;
            int row = (int)((mouseY - (top + 34)) / 34);
            if (row >= 0 && row < MODULES.get(c).size()) {
                enabled[c][row] = !enabled[c][row];
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
