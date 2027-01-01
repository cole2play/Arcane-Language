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
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class ArcaneLanguageClient implements ClientModInitializer {
    public static int mana = 100;
    public static String selectedSpell = "Lichtkugel";
    private static KeyBinding bookKey, selectKey, editorKey;
    @Override public void onInitializeClient() {
        bookKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.arcanelanguage.grimoire", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, "category.arcanelanguage"));
        selectKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.arcanelanguage.select_spell", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_R, "category.arcanelanguage"));
        editorKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.arcanelanguage.editor", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G, "category.arcanelanguage"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (bookKey.wasPressed()) client.setScreen(new GrimoireScreen(false));
            while (editorKey.wasPressed()) client.setScreen(new GrimoireScreen(true));
            while (selectKey.wasPressed()) { selectedSpell = selectedSpell.equals("Lichtkugel") ? "Heilkreis" : "Lichtkugel"; if (client.player != null) client.player.sendMessage(Text.literal("Ausgewählter Zauber: " + selectedSpell), true); }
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
    public static void cast(MinecraftClient client) {
        if (client.player == null || client.world == null) return;
        if (mana < 15) { client.player.sendMessage(Text.literal("Nicht genug Mana!"), true); return; }
        mana -= 15;
        if (selectedSpell.equals("Lichtkugel")) {
            for (int i=0;i<24;i++) { double a=i*Math.PI/12; client.world.addParticle(net.minecraft.particle.ParticleTypes.END_ROD, client.player.getX()+Math.cos(a)*1.2, client.player.getY()+1.0, client.player.getZ()+Math.sin(a)*1.2, 0, 0.02, 0); }
        } else {
            client.player.heal(4.0F);
            for (int i=0;i<18;i++) client.world.addParticle(net.minecraft.particle.ParticleTypes.HAPPY_VILLAGER, client.player.getX(), client.player.getY()+1, client.player.getZ(), (Math.random()-.5)*.4, Math.random()*.3, (Math.random()-.5)*.4);
        }
        client.player.sendMessage(Text.literal(selectedSpell + " gewirkt · Mana: " + mana), true);
    }
}
