package com.chainsawdevils.client;

import com.chainsawdevils.ChainsawDevils;
import com.chainsawdevils.DevilKind;
import com.chainsawdevils.entity.DevilEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class DevilRenderer extends MobEntityRenderer<DevilEntity, DevilModel> {
    private final Identifier texture;

    public DevilRenderer(EntityRendererFactory.Context ctx, DevilKind kind) {
        super(ctx, new DevilModel(ctx.getPart(ChainsawDevilsClient.layerOf(kind)), kind), kind.shadow);
        this.texture = Identifier.of(ChainsawDevils.MOD_ID, "textures/entity/" + kind.id + ".png");
    }

    @Override
    public Identifier getTexture(DevilEntity entity) {
        return texture;
    }
}
