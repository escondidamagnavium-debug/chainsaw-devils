package com.chainsawdevils.client;

import com.chainsawdevils.DevilKind;
import net.minecraft.client.model.*;

/** GERADO por tools_gen_models.py — edite o script e rode de novo, ou edite este arquivo à mão. */
public class DevilModels {
    public static TexturedModelData create(DevilKind kind) {
        return switch (kind) {
            case POCHITA -> pochita();
            case FUTURE -> future();
            case BOMB -> bomb();
            case FOX -> fox();
            case GHOST -> ghost();
            case DARKNESS -> darkness();
        };
    }

    private static TexturedModelData pochita() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0f, -9.0f, -4.0f, 6.0f, 5.0f, 8.0f), ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("head", ModelPartBuilder.create().uv(28, 0).cuboid(-3.0f, -3.0f, -2.5f, 6.0f, 6.0f, 5.0f).uv(50, 0).cuboid(-1.0f, -5.0f, -6.5f, 2.0f, 2.0f, 9.0f).uv(72, 0).cuboid(1.0f, -4.5f, 0.5f, 1.0f, 1.0f, 1.0f).uv(76, 0).cuboid(-2.0f, -4.5f, 0.5f, 1.0f, 1.0f, 1.0f).uv(80, 0).cuboid(1.0f, -4.5f, -2.5f, 1.0f, 1.0f, 1.0f).uv(84, 0).cuboid(-2.0f, -4.5f, -2.5f, 1.0f, 1.0f, 1.0f).uv(88, 0).cuboid(1.0f, -4.5f, -5.5f, 1.0f, 1.0f, 1.0f).uv(92, 0).cuboid(-2.0f, -4.5f, -5.5f, 1.0f, 1.0f, 1.0f).uv(96, 0).cuboid(-3.0f, -4.5f, 1.0f, 2.0f, 2.0f, 1.0f).uv(102, 0).cuboid(1.0f, -4.5f, 1.0f, 2.0f, 2.0f, 1.0f), ModelTransform.pivot(0.0f, 14.5f, -4.5f));
        root.addChild("leg_fl", ModelPartBuilder.create().uv(108, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 4.0f, 2.0f), ModelTransform.pivot(2.0f, 20.0f, -2.5f));
        root.addChild("leg_fr", ModelPartBuilder.create().uv(116, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 4.0f, 2.0f), ModelTransform.pivot(-2.0f, 20.0f, -2.5f));
        root.addChild("leg_bl", ModelPartBuilder.create().uv(0, 13).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 4.0f, 2.0f), ModelTransform.pivot(2.0f, 20.0f, 2.5f));
        root.addChild("leg_br", ModelPartBuilder.create().uv(8, 13).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 4.0f, 2.0f), ModelTransform.pivot(-2.0f, 20.0f, 2.5f));
        root.addChild("tail", ModelPartBuilder.create().uv(16, 13).cuboid(-0.5f, -1.0f, -0.0f, 1.0f, 1.0f, 4.0f), ModelTransform.pivot(0.0f, 16.0f, 4.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData future() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("skirt", ModelPartBuilder.create().uv(0, 0).cuboid(-5.0f, -12.0f, -3.5f, 10.0f, 12.0f, 7.0f), ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("body", ModelPartBuilder.create().uv(34, 0).cuboid(-4.0f, -22.0f, -2.0f, 8.0f, 10.0f, 4.0f), ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("head", ModelPartBuilder.create().uv(58, 0).cuboid(-4.0f, -4.0f, -4.0f, 8.0f, 8.0f, 8.0f).uv(90, 0).cuboid(-4.5f, -6.0f, 3.0f, 9.0f, 10.0f, 3.0f).uv(0, 19).cuboid(-4.5f, -5.0f, -4.5f, 9.0f, 1.0f, 9.0f), ModelTransform.pivot(0.0f, -2.0f, 0.0f));
        root.addChild("arm_l", ModelPartBuilder.create().uv(36, 19).cuboid(-1.5f, -0.0f, -1.5f, 3.0f, 11.0f, 3.0f), ModelTransform.pivot(5.5f, 2.0f, 0.0f));
        root.addChild("arm_r", ModelPartBuilder.create().uv(48, 19).cuboid(-1.5f, -0.0f, -1.5f, 3.0f, 11.0f, 3.0f), ModelTransform.pivot(-5.5f, 2.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData bomb() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("leg_l", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5f, -0.0f, -1.5f, 3.0f, 8.0f, 3.0f), ModelTransform.pivot(1.5f, 16.0f, 0.0f));
        root.addChild("leg_r", ModelPartBuilder.create().uv(12, 0).cuboid(-1.5f, -0.0f, -1.5f, 3.0f, 8.0f, 3.0f), ModelTransform.pivot(-1.5f, 16.0f, 0.0f));
        root.addChild("body", ModelPartBuilder.create().uv(24, 0).cuboid(-3.0f, -17.0f, -1.5f, 6.0f, 9.0f, 3.0f), ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("arm_l", ModelPartBuilder.create().uv(42, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 9.0f, 2.0f), ModelTransform.pivot(4.0f, 7.0f, 0.0f));
        root.addChild("arm_r", ModelPartBuilder.create().uv(50, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 9.0f, 2.0f), ModelTransform.pivot(-4.0f, 7.0f, 0.0f));
        root.addChild("head", ModelPartBuilder.create().uv(58, 0).cuboid(-4.0f, -4.0f, -4.0f, 8.0f, 8.0f, 8.0f).uv(90, 0).cuboid(-0.5f, -6.5f, -0.5f, 1.0f, 3.0f, 1.0f).uv(94, 0).cuboid(-0.5f, -7.5f, -0.5f, 1.0f, 1.0f, 1.0f), ModelTransform.pivot(0.0f, 3.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData fox() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0f, -12.0f, -5.0f, 6.0f, 6.0f, 10.0f), ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("leg_fl", ModelPartBuilder.create().uv(32, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 6.0f, 2.0f), ModelTransform.pivot(2.5f, 18.0f, -3.5f));
        root.addChild("leg_fr", ModelPartBuilder.create().uv(40, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 6.0f, 2.0f), ModelTransform.pivot(-2.5f, 18.0f, -3.5f));
        root.addChild("leg_bl", ModelPartBuilder.create().uv(48, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 6.0f, 2.0f), ModelTransform.pivot(2.5f, 18.0f, 3.5f));
        root.addChild("leg_br", ModelPartBuilder.create().uv(56, 0).cuboid(-1.0f, -0.0f, -1.0f, 2.0f, 6.0f, 2.0f), ModelTransform.pivot(-2.5f, 18.0f, 3.5f));
        root.addChild("head", ModelPartBuilder.create().uv(64, 0).cuboid(-3.0f, -2.5f, -3.0f, 6.0f, 5.0f, 6.0f).uv(88, 0).cuboid(-3.0f, -5.0f, 0.5f, 2.0f, 3.0f, 1.0f).uv(94, 0).cuboid(1.0f, -5.0f, 0.5f, 2.0f, 3.0f, 1.0f).uv(100, 0).cuboid(-1.5f, -0.5f, -7.0f, 3.0f, 3.0f, 4.0f).uv(0, 16).cuboid(-2.5f, 2.5f, -7.0f, 5.0f, 2.0f, 7.0f).uv(24, 16).cuboid(1.0f, 1.7000000000000002f, -7.0f, 1.0f, 1.0f, 1.0f).uv(28, 16).cuboid(-2.0f, 1.7000000000000002f, -7.0f, 1.0f, 1.0f, 1.0f), ModelTransform.pivot(0.0f, 11.5f, -6.0f));
        root.addChild("tail", ModelPartBuilder.create().uv(32, 16).cuboid(-1.5f, -1.5f, -0.0f, 3.0f, 3.0f, 8.0f).uv(54, 16).cuboid(-1.5f, -1.5f, 8.0f, 3.0f, 3.0f, 1.0f), ModelTransform.pivot(0.0f, 14.0f, 5.0f));
        root.addChild("tail2", ModelPartBuilder.create().uv(62, 16).cuboid(-1.5f, -1.5f, -0.0f, 3.0f, 3.0f, 8.0f).uv(84, 16).cuboid(-1.5f, -1.5f, 8.0f, 3.0f, 3.0f, 1.0f), ModelTransform.pivot(2.5f, 14.0f, 5.0f));
        root.addChild("tail3", ModelPartBuilder.create().uv(92, 16).cuboid(-1.5f, -1.5f, -0.0f, 3.0f, 3.0f, 8.0f).uv(114, 16).cuboid(-1.5f, -1.5f, 8.0f, 3.0f, 3.0f, 1.0f), ModelTransform.pivot(-2.5f, 14.0f, 5.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData ghost() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("forearm", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0f, -16.0f, -2.0f, 4.0f, 16.0f, 4.0f), ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("head", ModelPartBuilder.create().uv(16, 0).cuboid(-4.0f, -7.0f, -1.5f, 8.0f, 7.0f, 3.0f).uv(38, 0).cuboid(-4.0f, -13.0f, -1.0f, 2.0f, 6.0f, 2.0f).uv(46, 0).cuboid(-2.0f, -14.0f, -1.0f, 2.0f, 7.0f, 2.0f).uv(54, 0).cuboid(0.0f, -14.0f, -1.0f, 2.0f, 7.0f, 2.0f).uv(62, 0).cuboid(2.0f, -13.0f, -1.0f, 2.0f, 6.0f, 2.0f).uv(70, 0).cuboid(4.0f, -5.0f, -1.0f, 2.0f, 4.0f, 2.0f), ModelTransform.pivot(0.0f, 8.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

    private static TexturedModelData darkness() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("leg_l", ModelPartBuilder.create().uv(0, 0).cuboid(-2.5f, -0.0f, -2.5f, 5.0f, 12.0f, 5.0f), ModelTransform.pivot(2.5f, 12.0f, 0.0f));
        root.addChild("leg_r", ModelPartBuilder.create().uv(20, 0).cuboid(-2.5f, -0.0f, -2.5f, 5.0f, 12.0f, 5.0f), ModelTransform.pivot(-2.5f, 12.0f, 0.0f));
        root.addChild("body", ModelPartBuilder.create().uv(40, 0).cuboid(-5.0f, -26.0f, -3.0f, 10.0f, 14.0f, 6.0f), ModelTransform.pivot(0.0f, 24.0f, 0.0f));
        root.addChild("arm_l", ModelPartBuilder.create().uv(72, 0).cuboid(-2.0f, -0.0f, -2.0f, 4.0f, 14.0f, 4.0f).uv(88, 0).cuboid(-2.0f, 14.0f, -2.0f, 4.0f, 1.0f, 4.0f), ModelTransform.pivot(7.0f, -2.0f, 0.0f));
        root.addChild("arm_r", ModelPartBuilder.create().uv(104, 0).cuboid(-2.0f, -0.0f, -2.0f, 4.0f, 14.0f, 4.0f).uv(0, 20).cuboid(-2.0f, 14.0f, -2.0f, 4.0f, 1.0f, 4.0f), ModelTransform.pivot(-7.0f, -2.0f, 0.0f));
        root.addChild("head", ModelPartBuilder.create().uv(16, 20).cuboid(-4.0f, -4.0f, -4.0f, 8.0f, 8.0f, 8.0f).uv(48, 20).cuboid(2.0f, -8.5f, -1.0f, 2.0f, 5.0f, 2.0f).uv(56, 20).cuboid(-4.0f, -8.5f, -1.0f, 2.0f, 5.0f, 2.0f), ModelTransform.pivot(0.0f, -6.0f, 0.0f));
        return TexturedModelData.of(data, 128, 128);
    }

}
