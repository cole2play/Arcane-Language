package de.arcanelanguage;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArcaneLanguage implements ModInitializer {
    public static final String MOD_ID = "arcanelanguage";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static Item GRIMOIRE;
    public static Item FIRE_RUNE, WATER_RUNE, LIGHT_RUNE, SPACE_RUNE, HEALING_RUNE;
    private static Item register(String name) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), new Item(new Item.Settings().maxCount(1)));
    }
    @Override public void onInitialize() {
        GRIMOIRE = register("grimoire");
        FIRE_RUNE = register("fire_rune"); WATER_RUNE = register("water_rune");
        LIGHT_RUNE = register("light_rune"); SPACE_RUNE = register("space_rune"); HEALING_RUNE = register("healing_rune");
        LOGGER.info("Arcane Language 0.2.0 initialized");
    }
}
