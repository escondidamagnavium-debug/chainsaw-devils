package com.chainsawdevils.client;

import com.chainsawdevils.ChainsawDevils;
import com.chainsawdevils.entity.MakimaEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.util.Identifier;

public class MakimaRenderer extends MobEntityRenderer<MakimaEntity, PlayerEntityModel<MakimaEntity>> {
    private static final Identifier TEXTURE = Identifier.of(ChainsawDevils.MOD_ID, "textures/entity/makima.png");

    public MakimaRenderer(EntityRendererFactory.Context ctx) {
        // 2º argumento: true = braços finos (skin "slim/Alex"), false = braços grossos (skin "classic/Steve")
        super(ctx, new PlayerEntityModel<>(ctx.getPart(EntityModelLayers.PLAYER), false), 0.5f);
    }

    @Override
    public Identifier getTexture(MakimaEntity entity) {
        return TEXTURE;
    }
}
