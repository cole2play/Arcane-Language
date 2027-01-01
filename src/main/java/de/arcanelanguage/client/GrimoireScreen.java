package de.arcanelanguage.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class GrimoireScreen extends Screen {
    private final boolean editor;
    private int tab = 0;
    public GrimoireScreen(boolean editor) { super(Text.literal("Arcane Language")); this.editor = editor; }
    @Override protected void init() {
        int cx = width/2, top = height/2-92;
        addDrawableChild(ButtonWidget.builder(Text.literal("Zauber"), b -> tab=0).dimensions(cx-150, top, 96, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Runen"), b -> tab=1).dimensions(cx-50, top, 96, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Schließen"), b -> close()).dimensions(cx+54, top, 96, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Lichtkugel auswählen"), b -> ArcaneLanguageClient.selectedSpell="Lichtkugel").dimensions(cx-145, top+118, 140, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Heilkreis auswählen"), b -> ArcaneLanguageClient.selectedSpell="Heilkreis").dimensions(cx+5, top+118, 140, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Zauber wirken · 15 Mana"), b -> ArcaneLanguageClient.cast(client)).dimensions(cx-75, top+148, 150, 20).build());
    }
    @Override public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int cx=width/2, top=height/2-105;
        ctx.fill(cx-170, top, cx+170, top+202, 0xF0181428);
        ctx.fill(cx-170, top, cx+170, top+3, 0xFF9B78E8);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("✦  ARCANUM  ✦"), cx, top+13, 0xFFE8D8FF);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal(editor ? "RUNEN-WERKSTATT" : "ZAUBERGRIMOIRE"), cx, top+34, 0xFFBDA9F4);
        if (tab==0) {
            ctx.drawText(textRenderer, Text.literal("Wähle einen gespeicherten Zauber und wirke ihn."), cx-145, top+65, 0xFFE6E0F5, false);
            ctx.drawText(textRenderer, Text.literal("Aktiv: " + ArcaneLanguageClient.selectedSpell), cx-145, top+84, 0xFF65D9E8, false);
            ctx.drawText(textRenderer, Text.literal("Mana: " + ArcaneLanguageClient.mana + "/100"), cx-145, top+99, 0xFF65D9E8, false);
        } else {
            ctx.drawText(textRenderer, Text.literal("RUNEN-KATALOG"), cx-145, top+65, 0xFFE6E0F5, false);
            ctx.drawText(textRenderer, Text.literal("Feuer · Wasser · Licht · Raum · Heilung"), cx-145, top+84, 0xFFBDA9F4, false);
            ctx.drawText(textRenderer, Text.literal("Wähle Runen, um sie später in Zauber zu kombinieren."), cx-145, top+100, 0xFFE6E0F5, false);
        }
        super.render(ctx, mouseX, mouseY, delta);
    }
}
