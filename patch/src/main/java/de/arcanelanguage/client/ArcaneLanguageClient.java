package de.arcanelanguage.client;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
public class ArcaneLanguageClient implements ClientModInitializer {
 public static int mana=100; public static String spell="Lichtkugel"; private static KeyBinding book,editor,next,cast; private static int regenTicks;
 @Override public void onInitializeClient(){
  book=key("key.arcanelanguage.book",GLFW.GLFW_KEY_K); editor=key("key.arcanelanguage.editor",GLFW.GLFW_KEY_G); next=key("key.arcanelanguage.next",GLFW.GLFW_KEY_R); cast=key("key.arcanelanguage.cast",GLFW.GLFW_KEY_V);
  ClientTickEvents.END_CLIENT_TICK.register(c->{if(c.player!=null&&mana<100&&++regenTicks>=20){mana++;regenTicks=0;}while(book.wasPressed())c.setScreen(new GrimoireScreen(false));while(editor.wasPressed())c.setScreen(new GrimoireScreen(true));while(next.wasPressed()){spell=spell.equals("Lichtkugel")?"Heilkreis":"Lichtkugel";if(c.player!=null)c.player.sendMessage(Text.literal("Zauber: "+spell),true);}while(cast.wasPressed())cast(c);});
  HudRenderCallback.EVENT.register((d,t)->{MinecraftClient c=MinecraftClient.getInstance();if(c.player==null)return;int x=10,y=c.getWindow().getScaledHeight()-32;d.fill(x-3,y-3,x+104,y+20,0xBB171329);d.fill(x,y,x+100,y+7,0xFF39304F);d.fill(x,y,x+mana,y+7,0xFF65D9E8);d.drawText(c.textRenderer,Text.literal("Mana "+mana+"/100"),x,y+9,0xFFE9E2FF,true);});
 }
 private static KeyBinding key(String id,int key){return KeyBindingHelper.registerKeyBinding(new KeyBinding(id,InputUtil.Type.KEYSYM,key,"category.arcanelanguage"));}
 public static void cast(MinecraftClient c){if(c.player==null||c.world==null)return;if(mana<15){c.player.sendMessage(Text.literal("Nicht genug Mana"),true);return;}mana-=15;if(spell.equals("Lichtkugel")){for(int i=0;i<32;i++){double a=i*Math.PI/16;c.world.addParticle(ParticleTypes.END_ROD,c.player.getX()+Math.cos(a)*1.3,c.player.getY()+1,c.player.getZ()+Math.sin(a)*1.3,0,.01,0);}}else{c.player.heal(4);for(int i=0;i<24;i++)c.world.addParticle(ParticleTypes.HAPPY_VILLAGER,c.player.getX(),c.player.getY()+1,c.player.getZ(),(Math.random()-.5)*.4,Math.random()*.25,(Math.random()-.5)*.4);}c.player.sendMessage(Text.literal(spell+" gewirkt · Mana "+mana),true);}
}