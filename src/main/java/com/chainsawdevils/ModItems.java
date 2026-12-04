package com.chainsawdevils;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class ModItems {
    public static void register() {
        List<Item> eggs = new ArrayList<>();
        eggs.add(egg("makima_spawn_egg", new SpawnEggItem(ModEntities.MAKIMA, 0xB5282F, 0xF2D388, new Item.Settings())));
        for (DevilKind kind : DevilKind.values()) {
            eggs.add(egg(kind.id + "_spawn_egg",
                    new SpawnEggItem(ModEntities.DEVILS.get(kind), kind.eggPrimary, kind.eggSecondary, new Item.Settings())));
        }
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> eggs.forEach(entries::add));
    }

    private static Item egg(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(ChainsawDevils.MOD_ID, name), item);
    }
}
