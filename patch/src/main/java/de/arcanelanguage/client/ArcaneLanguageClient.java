package de.arcanelanguage.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class ArcaneLanguageClient implements ClientModInitializer {
    private static KeyBinding openGrimoire;
    private static KeyBinding castSpell;
    private static int mana = 100;
    private static int regenTicks = 0;

    @Override
    public void onInitializeClient() {
        openGrimoire = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.arcanelanguage.open_grimoire", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_B,
                "category.arcanelanguage"
        ));
        castSpell = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.arcanelanguage.cast_spell", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_R,
                "category.arcanelanguage"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGrimoire.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new GrimoireScreen());
            }
            while (castSpell.wasPressed()) {
                if (client.player != null && client.currentScreen == null) {
                    if (mana >= 20) {
                        mana -= 20;
                        client.player.sendMessage(Text.literal("§dArcane Language: §f20 Mana verwendet. (Zaubereffekt folgt in einem späteren Update.)"), true);
                    } else {
                        client.player.sendMessage(Text.literal("§cNicht genug Mana!"), true);
                    }
                }
            }
            if (++regenTicks >= 20) {
                regenTicks = 0;
                if (mana < 100) mana = Math.min(100, mana + 2);
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            int x = 10;
            int y = drawContext.getScaledWindowHeight() - 28;
            drawContext.fill(x, y, x + 104, y + 9, 0xCC171322);
            drawContext.fill(x + 2, y + 2, x + 2 + mana, y + 7, 0xFF9B59D0);
            drawContext.drawText(clientTextRenderer(), "Mana " + mana + "/100", x + 3, y - 10, 0xFFE9D9FF, true);
        });
    }

    private static net.minecraft.client.font.TextRenderer clientTextRenderer() {
        return net.minecraft.client.MinecraftClient.getInstance().textRenderer;
    }
}
