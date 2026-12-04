package com.chainsawdevils;

import com.chainsawdevils.entity.DevilEntity;
import com.chainsawdevils.entity.MakimaEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.Map;

public class ModEntities {
    public static EntityType<MakimaEntity> MAKIMA;
    public static final Map<DevilKind, EntityType<DevilEntity>> DEVILS = new EnumMap<>(DevilKind.class);

    public static void register() {
        MAKIMA = Registry.register(Registries.ENTITY_TYPE,
                Identifier.of(ChainsawDevils.MOD_ID, "makima"),
                FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, MakimaEntity::new)
                        .dimensions(EntityDimensions.fixed(0.6f, 1.8f))
                        .build());
        FabricDefaultAttributeRegistry.register(MAKIMA, MakimaEntity.createAttributes());

        for (DevilKind kind : DevilKind.values()) {
            EntityType<DevilEntity> type = Registry.register(Registries.ENTITY_TYPE,
                    Identifier.of(ChainsawDevils.MOD_ID, kind.id),
                    FabricEntityTypeBuilder.<DevilEntity>create(SpawnGroup.CREATURE,
                                    (t, w) -> new DevilEntity(t, w, kind))
                            .dimensions(EntityDimensions.fixed(kind.width, kind.height))
                            .build());
            FabricDefaultAttributeRegistry.register(type, DevilEntity.createAttributes(kind));
            DEVILS.put(kind, type);
        }
    }
}
