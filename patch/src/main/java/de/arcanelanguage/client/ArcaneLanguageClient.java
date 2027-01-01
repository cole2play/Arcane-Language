package de.arcanelanguage.client;

import de.arcanelanguage.ArcaneLanguage;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ArcaneLanguageClient implements ClientModInitializer {
    public static int mana = 100;
    public static String selectedSpell = "Lichtkugel";
    private static KeyBinding bookKey, editorKey;

    @Override
    public void onInitializeClient() {
        bookKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.arcanelanguage.grimoire", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, "category.arcanelanguage"));
        editorKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.arcanelanguage.editor", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G, "category.arcanelanguage"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (bookKey.wasPressed()) client.setScreen(new GrimoireScreen(false));
            while (editorKey.wasPressed()) client.setScreen(new GrimoireScreen(true));
            if (client.player != null && client.world != null && client.world.getTime() % 20 == 0 && mana < 100) mana++;
        });
        HudRenderCallback.EVENT.register((draw, tickCounter) -> {
            MinecraftClient c = MinecraftClient.getInstance();
            if (c.player == null) return;
            int x = 10, y = c.getWindow().getScaledHeight() - 34;
            draw.fill(x - 4, y - 4, x + 106, y + 22, 0xAA171329);
            draw.fill(x, y, x + 100, y + 7, 0xFF39304F);
            draw.fill(x, y, x + mana, y + 7, 0xFF65D9E8);
            draw.drawText(c.textRenderer, Text.literal("Mana " + mana + "/100"), x, y + 10, 0xFFE9E2FF, true);
        });
    }
}
