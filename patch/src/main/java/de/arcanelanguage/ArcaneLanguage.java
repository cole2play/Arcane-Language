package de.arcanelanguage;
import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class ArcaneLanguage implements ModInitializer {
 public static final String MOD_ID="arcanelanguage";
 public static final Logger LOGGER=LoggerFactory.getLogger(MOD_ID);
 private static Item reg(String id){return Registry.register(Registries.ITEM,Identifier.of(MOD_ID,id),new Item(new Item.Settings().maxCount(1)));}
 @Override public void onInitialize(){reg("grimoire");reg("fire_rune");reg("water_rune");reg("light_rune");reg("space_rune");reg("healing_rune");LOGGER.info("Arcane Language 0.2.0 loaded");}
}