package de.arcanelanguage.client;

import de.arcanelanguage.ArcaneLanguage;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.List;

public class GrimoireScreen extends Screen {
    private static final int PANEL = 0xF0181428;
    private static final int PURPLE = 0xFF9B78E8;
    private static final int TEXT = 0xFFE9E2FF;

    private record Rune(String id, String name, String category, ItemStack stack, String description) {}
    private final List<String> categories = List.of("Alle", "Projektil", "Elemente", "Licht & Schatten", "Heilung", "Schutz", "Raum & Zeit", "Beschwörung");
    private final List<Rune> runes = List.of(
        new Rune("projectile_rune","Projektilrune","Projektil",new ItemStack(ArcaneLanguage.PROJECTILE_RUNE),"Grundform für gerichtete Zauber."),
        new Rune("fire_rune","Feuerrune","Elemente",new ItemStack(ArcaneLanguage.FIRE_RUNE),"Feuer-Energie und Wärme."),
        new Rune("water_rune","Wasserrune","Elemente",new ItemStack(ArcaneLanguage.WATER_RUNE),"Wasser formen und bewegen."),
        new Rune("earth_rune","Erdrune","Elemente",new ItemStack(ArcaneLanguage.EARTH_RUNE),"Erde und Stein beeinflussen."),
        new Rune("air_rune","Luftrune","Elemente",new ItemStack(ArcaneLanguage.AIR_RUNE),"Luft und Wind lenken."),
        new Rune("light_rune","Lichtrune","Licht & Schatten",new ItemStack(ArcaneLanguage.LIGHT_RUNE),"Licht bündeln und erzeugen."),
        new Rune("shadow_rune","Schattenrune","Licht & Schatten",new ItemStack(ArcaneLanguage.SHADOW_RUNE),"Schattenmagie kanalisieren."),
        new Rune("healing_rune","Heilrune","Heilung",new ItemStack(ArcaneLanguage.HEALING_RUNE),"Lebenskraft wiederherstellen."),
        new Rune("shield_rune","Schildrune","Schutz",new ItemStack(ArcaneLanguage.SHIELD_RUNE),"Magische Schutzfelder formen."),
        new Rune("space_rune","Raumrune","Raum & Zeit",new ItemStack(ArcaneLanguage.SPACE_RUNE),"Raum verzerren und Wege öffnen."),
        new Rune("time_rune","Zeitrune","Raum & Zeit",new ItemStack(ArcaneLanguage.TIME_RUNE),"Zeitenergie bündeln."),
        new Rune("summon_rune","Beschwörungsrune","Beschwörung",new ItemStack(ArcaneLanguage.SUMMON_RUNE),"Energieformen herbeirufen.")
    );

    private int categoryScroll = 0;
    private int selectedCategory = 0;
    private int page = 0;
    private boolean editor;

    public GrimoireScreen(boolean editor) {
        super(Text.literal("Arcane Language"));
        this.editor = editor;
    }

    @Override
    protected void init() {}

    private List<Rune> visibleRunes() {
        String category = categories.get(selectedCategory);
        return runes.stream().filter(r -> category.equals("Alle") || r.category().equals(category)).toList();
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int left = Math.max(12, width / 2 - 205);
        int top = Math.max(12, height / 2 - 112);
        int right = Math.min(width - 12, left + 410);
        int bottom = Math.min(height - 12, top + 224);

        ctx.fill(left, top, right, bottom, PANEL);
        ctx.fill(left, top, right, top + 3, PURPLE);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("✦ ARCANUM · RUNENKATALOG ✦"), (left + right) / 2, top + 10, TEXT);

        int sideX = left + 10, sideY = top + 34, sideW = 112;
        ctx.fill(sideX, sideY, sideX + sideW, bottom - 30, 0xAA0D0B17);
        ctx.drawText(textRenderer, Text.literal("KATEGORIEN"), sideX + 6, sideY + 6, 0xFFBDA9F4, false);
        int visibleCategories = Math.max(1, (bottom - sideY - 28) / 20);
        for (int i = 0; i < visibleCategories; i++) {
            int index = categoryScroll + i;
            if (index >= categories.size()) break;
            int y = sideY + 22 + i * 20;
            boolean selected = index == selectedCategory;
            if (selected) ctx.fill(sideX + 3, y - 2, sideX + sideW - 3, y + 16, 0xFF40305E);
            ctx.drawText(textRenderer, Text.literal(categories.get(index)), sideX + 7, y + 2, selected ? 0xFFFFFFFF : 0xFFD4CBE8, false);
        }
        ctx.drawText(textRenderer, Text.literal("Mausrad: Kategorien"), sideX + 4, bottom - 43, 0xFF8F86A5, false);

        int contentX = sideX + sideW + 12;
        int contentW = right - contentX - 10;
        ctx.drawText(textRenderer, Text.literal(categories.get(selectedCategory)), contentX + 2, sideY + 6, 0xFF65D9E8, false);

        List<Rune> filtered = visibleRunes();
        int perPage = 6;
        int pages = Math.max(1, (filtered.size() + perPage - 1) / perPage);
        page = Math.min(page, pages - 1);
        int start = page * perPage;
        for (int i = start; i < Math.min(filtered.size(), start + perPage); i++) {
            Rune rune = filtered.get(i);
            int local = i - start;
            int col = local % 2, row = local / 2;
            int cardX = contentX + col * (contentW / 2);
            int cardY = sideY + 27 + row * 48;
            int cardW = contentW / 2 - 4;
            ctx.fill(cardX, cardY, cardX + cardW, cardY + 43, 0xAA282238);
            ctx.drawItem(rune.stack(), cardX + 6, cardY + 7);
            ctx.drawText(textRenderer, Text.literal(rune.name()), cardX + 28, cardY + 7, TEXT, false);
            ctx.drawText(textRenderer, Text.literal(rune.description()), cardX + 28, cardY + 21, 0xFFAAA1BE, false);
        }

        ctx.fill(contentX, bottom - 25, right - 10, bottom - 7, 0xAA0D0B17);
        ctx.drawText(textRenderer, Text.literal("Seite " + (page + 1) + "/" + pages), contentX + 5, bottom - 20, TEXT, false);
        ctx.drawText(textRenderer, Text.literal("‹"), right - 58, bottom - 22, page > 0 ? 0xFFFFFFFF : 0xFF777080, false);
        ctx.drawText(textRenderer, Text.literal("›"), right - 30, bottom - 22, page < pages - 1 ? 0xFFFFFFFF : 0xFF777080, false);
        ctx.drawText(textRenderer, Text.literal("Kategorien links anklicken · Mausrad zum Scrollen"), left + 10, bottom + 3, 0xFFAAA1BE, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int left = Math.max(12, width / 2 - 205);
        int top = Math.max(12, height / 2 - 112);
        int sideX = left + 10, sideY = top + 34;
        if (mouseX >= sideX && mouseX <= sideX + 112 && mouseY >= sideY && mouseY <= height / 2 + 95) {
            categoryScroll = Math.max(0, Math.min(categories.size() - 1, categoryScroll + (verticalAmount < 0 ? 1 : -1)));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int left = Math.max(12, width / 2 - 205);
            int top = Math.max(12, height / 2 - 112);
            int sideX = left + 10, sideY = top + 34;
            int right = Math.min(width - 12, left + 410);
            int bottom = Math.min(height - 12, top + 224);
            int visibleCategories = Math.max(1, (bottom - sideY - 28) / 20);
            for (int i = 0; i < visibleCategories; i++) {
                int index = categoryScroll + i;
                int y = sideY + 22 + i * 20;
                if (index < categories.size() && mouseX >= sideX && mouseX <= sideX + 112 && mouseY >= y - 2 && mouseY <= y + 16) {
                    selectedCategory = index;
                    page = 0;
                    return true;
                }
            }
            int contentX = sideX + 124;
            if (mouseY >= bottom - 25 && mouseY <= bottom - 7) {
                if (mouseX >= right - 66 && mouseX < right - 38) page = Math.max(0, page - 1);
                if (mouseX >= right - 38 && mouseX <= right - 10) {
                    int pages = Math.max(1, (visibleRunes().size() + 5) / 6);
                    page = Math.min(pages - 1, page + 1);
                }
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
