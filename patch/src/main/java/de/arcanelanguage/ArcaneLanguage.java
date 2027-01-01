package de.arcanelanguage;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArcaneLanguage implements ModInitializer {
    public static final String MOD_ID = "arcanelanguage";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Item GRIMOIRE;
    public static Item PROJECTILE_RUNE, FIRE_RUNE, WATER_RUNE, EARTH_RUNE, AIR_RUNE;
    public static Item LIGHT_RUNE, SHADOW_RUNE, HEALING_RUNE, SHIELD_RUNE;
    public static Item SPACE_RUNE, TIME_RUNE, SUMMON_RUNE;
    public static ItemGroup ARCANE_GROUP;

    private static Item register(String name) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name),
                new Item(new Item.Settings().maxCount(1)));
    }

    @Override
    public void onInitialize() {
        GRIMOIRE = register("grimoire");
        PROJECTILE_RUNE = register("projectile_rune");
        FIRE_RUNE = register("fire_rune");
        WATER_RUNE = register("water_rune");
        EARTH_RUNE = register("earth_rune");
        AIR_RUNE = register("air_rune");
        LIGHT_RUNE = register("light_rune");
        SHADOW_RUNE = register("shadow_rune");
        HEALING_RUNE = register("healing_rune");
        SHIELD_RUNE = register("shield_rune");
        SPACE_RUNE = register("space_rune");
        TIME_RUNE = register("time_rune");
        SUMMON_RUNE = register("summon_rune");

        RegistryKey<ItemGroup> groupKey = RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(MOD_ID, "arcane_language"));
        ARCANE_GROUP = Registry.register(Registries.ITEM_GROUP,
                Identifier.of(MOD_ID, "arcane_language"),
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(GRIMOIRE))
                        .displayName(Text.translatable("itemGroup.arcanelanguage.arcane_language"))
                        .build());

        ItemGroupEvents.modifyEntriesEvent(groupKey).register(entries -> {
            entries.add(GRIMOIRE);
            entries.add(PROJECTILE_RUNE);
            entries.add(FIRE_RUNE);
            entries.add(WATER_RUNE);
            entries.add(EARTH_RUNE);
            entries.add(AIR_RUNE);
            entries.add(LIGHT_RUNE);
            entries.add(SHADOW_RUNE);
            entries.add(HEALING_RUNE);
            entries.add(SHIELD_RUNE);
            entries.add(SPACE_RUNE);
            entries.add(TIME_RUNE);
            entries.add(SUMMON_RUNE);
        });

        // Keep the runes visible in the vanilla Creative inventory as well.
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(GRIMOIRE);
            entries.add(PROJECTILE_RUNE);
            entries.add(FIRE_RUNE);
            entries.add(WATER_RUNE);
            entries.add(EARTH_RUNE);
            entries.add(AIR_RUNE);
            entries.add(LIGHT_RUNE);
            entries.add(SHADOW_RUNE);
            entries.add(HEALING_RUNE);
            entries.add(SHIELD_RUNE);
            entries.add(SPACE_RUNE);
            entries.add(TIME_RUNE);
            entries.add(SUMMON_RUNE);
        });

        LOGGER.info("Arcane Language rune catalogue initialized");
    }
}
