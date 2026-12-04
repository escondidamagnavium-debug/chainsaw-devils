package com.chainsawdevils;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

public enum DevilKind {
    //            id               nome PT                       preço            qtd  vida  vel   dano  larg  alt   sombra  ovo1      ovo2
    POCHITA("pochita", "Pochita", Items.IRON_INGOT, 16, 24, 0.32, 7, 0.6f, 0.9f, 0.4f, 0xE4772C, 0x9AA0A6),
    FUTURE("future_devil", "Demônio do Futuro", Items.ENDER_EYE, 4, 40, 0.26, 5, 0.7f, 2.2f, 0.5f, 0x241A36, 0x7A1FFF),
    BOMB("bomb_devil", "Demônio da Bomba", Items.TNT, 8, 30, 0.30, 4, 0.6f, 1.8f, 0.4f, 0x2B2B2B, 0xFF5A1F),
    FOX("fox_devil", "Demônio da Raposa (Kon)", Items.COOKED_CHICKEN, 8, 28, 0.34, 6, 0.8f, 1.2f, 0.5f, 0xF3F1EA, 0xC0392B),
    GHOST("ghost_devil", "Demônio Fantasma", Items.PHANTOM_MEMBRANE, 6, 34, 0.25, 6, 0.7f, 1.9f, 0.4f, 0xCFE8FF, 0x8FB8E0),
    DARKNESS("darkness_devil", "Demônio da Escuridão", Items.WITHER_SKELETON_SKULL, 1, 100, 0.28, 14, 1.0f, 2.6f, 0.8f, 0x0D0D12, 0xFF1A1A);

    public final String id;
    public final String displayName;
    public final Item priceItem;
    public final int priceCount;
    public final double health;
    public final double speed;
    public final double damage;
    public final float width;
    public final float height;
    public final float shadow;
    public final int eggPrimary;
    public final int eggSecondary;

    DevilKind(String id, String displayName, Item priceItem, int priceCount, double health, double speed,
              double damage, float width, float height, float shadow, int eggPrimary, int eggSecondary) {
        this.id = id;
        this.displayName = displayName;
        this.priceItem = priceItem;
        this.priceCount = priceCount;
        this.health = health;
        this.speed = speed;
        this.damage = damage;
        this.width = width;
        this.height = height;
        this.shadow = shadow;
        this.eggPrimary = eggPrimary;
        this.eggSecondary = eggSecondary;
    }
}
