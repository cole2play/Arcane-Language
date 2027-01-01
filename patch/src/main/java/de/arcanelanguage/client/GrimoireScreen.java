package de.arcanelanguage.client;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
public class GrimoireScreen extends Screen {
 private final boolean editor; private int tab;
 public GrimoireScreen(boolean editor){super(Text.literal("Arcane Language"));this.editor=editor;}
 @Override protected void init(){int x=width/2,y=height/2-90;
  addDrawableChild(ButtonWidget.builder(Text.literal("Zauber"),b->{tab=0;clearAndInit();}).dimensions(x-150,y,90,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Runen"),b->{tab=1;clearAndInit();}).dimensions(x-55,y,90,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Schließen"),b->close()).dimensions(x+40,y,110,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Lichtkugel"),b->ArcaneLanguageClient.spell="Lichtkugel").dimensions(x-140,y+112,90,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Heilkreis"),b->ArcaneLanguageClient.spell="Heilkreis").dimensions(x-45,y+112,90,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Wirken (15 Mana)"),b->ArcaneLanguageClient.cast(client)).dimensions(x+50,y+112,120,20).build());
 }
 @Override public void render(DrawContext d,int mx,int my,float delta){renderBackground(d,mx,my,delta);int x=width/2,y=height/2-105;d.fill(x-175,y,x+175,y+190,0xF0181428);d.fill(x-175,y,x+175,y+3,0xFF9B78E8);d.drawCenteredTextWithShadow(textRenderer,Text.literal("✦ ARCANUM ✦"),x,y+12,0xFFE8D8FF);d.drawCenteredTextWithShadow(textRenderer,Text.literal(editor?"RUNEN-WERKSTATT":"ZAUBERGRIMOIRE"),x,y+33,0xFFBDA9F4);
  if(tab==0){d.drawText(textRenderer,Text.literal("Aktiver Zauber: "+ArcaneLanguageClient.spell),x-150,y+62,0xFF65D9E8,false);d.drawText(textRenderer,Text.literal("Mana: "+ArcaneLanguageClient.mana+"/100"),x-150,y+80,0xFFE6E0F5,false);d.drawText(textRenderer,Text.literal("K: Buch  |  G: Werkstatt  |  R: Zauber wechseln  |  V: Wirken"),x-150,y+96,0xFFE6E0F5,false);}
  else{d.drawText(textRenderer,Text.literal("RUNENKATALOG"),x-150,y+62,0xFFE6E0F5,false);d.drawText(textRenderer,Text.literal("Feuer · Wasser · Licht · Raum · Heilung"),x-150,y+82,0xFFBDA9F4,false);d.drawText(textRenderer,Text.literal("Runensteine: /give @s arcanelanguage:fire_rune"),x-150,y+100,0xFFE6E0F5,false);}
  super.render(d,mx,my,delta);
 }
}