package com.thesummoner.client.gui;

import com.thesummoner.TheSummonerClient;
import com.thesummoner.network.CastSpellPayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

/** Segure B, leve o cursor ate a magia e solte. */
public class RuneWheelScreen extends Screen {

    private int selected = -1;

    public RuneWheelScreen() {
        super(Component.literal("Runas"));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        int cx = this.width / 2;
        int cy = this.height / 2;
        int dx = graphics.mouseX() - cx;
        this.selected = dx < -20 ? 0 : (dx > 20 ? 1 : -1);

        super.extractRenderState(graphics);

        option(graphics, cx - 130, cy, "§6Bola de Fogo", "10 de mana", this.selected == 0);
        option(graphics, cx + 30, cy, "§bEscudo de Mana", "15 de mana", this.selected == 1);
        graphics.fill(cx - 2, cy - 2, cx + 2, cy + 2, 0xFF38BDF8);
        graphics.text(this.font, "Solte B para lançar", cx - 48, cy + 34, 0xFFFFFFFF, true);
    }

    private void option(GuiGraphicsExtractor graphics, int x, int cy, String name, String cost, boolean active) {
        graphics.fill(x, cy - 22, x + 100, cy + 22, active ? 0xEE4C1D95 : 0xAA14101C);
        graphics.text(this.font, name, x + 10, cy - 12, 0xFFFFFFFF, true);
        graphics.text(this.font, cost, x + 10, cy + 3, 0xFFCBD5E1, true);
    }

    @Override
    public boolean keyReleased(KeyEvent event) {
        if (TheSummonerClient.RUNE_KEY.matches(event)) {
            if (this.selected >= 0) {
                ClientPlayNetworking.send(new CastSpellPayload(this.selected));
            }
            this.onClose();
            return true;
        }
        return super.keyReleased(event);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
