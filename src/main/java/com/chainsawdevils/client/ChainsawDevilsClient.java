package com.chainsawdevils.client;

import com.chainsawdevils.ChainsawDevils;
import com.chainsawdevils.DevilKind;
import com.chainsawdevils.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.Map;

public class ChainsawDevilsClient implements ClientModInitializer {
    private static final Map<DevilKind, EntityModelLayer> LAYERS = new EnumMap<>(DevilKind.class);

    public static EntityModelLayer layerOf(DevilKind kind) {
        return LAYERS.computeIfAbsent(kind, k -> new EntityModelLayer(Identifier.of(ChainsawDevils.MOD_ID, k.id), "main"));
    }

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.MAKIMA, MakimaRenderer::new);
        for (DevilKind kind : DevilKind.values()) {
            EntityModelLayerRegistry.registerModelLayer(layerOf(kind), () -> DevilModels.create(kind));
            EntityRendererRegistry.register(ModEntities.DEVILS.get(kind), ctx -> new DevilRenderer(ctx, kind));
        }
    }
}
