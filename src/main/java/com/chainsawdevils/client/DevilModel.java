package com.chainsawdevils.client;

import com.chainsawdevils.DevilKind;
import com.chainsawdevils.entity.DevilEntity;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

/** Modelo genérico: anima partes pelo nome (head, leg_l/leg_r, arm_l/arm_r, leg_fl/fr/bl/br, tail, tail2, tail3). */
public class DevilModel extends EntityModel<DevilEntity> {
    private final ModelPart root;
    private final DevilKind kind;

    public DevilModel(ModelPart root, DevilKind kind) {
        this.root = root;
        this.kind = kind;
    }

    private ModelPart part(String name) {
        return root.hasChild(name) ? root.getChild(name) : null;
    }

    @Override
    public void setAngles(DevilEntity entity, float limbAngle, float limbDistance, float age, float headYaw, float headPitch) {
        float c = MathHelper.cos(limbAngle * 0.6662f) * 1.4f * limbDistance;

        ModelPart head = part("head");
        if (head != null) {
            head.yaw = headYaw * MathHelper.RADIANS_PER_DEGREE;
            head.pitch = kind == DevilKind.GHOST ? 0f : headPitch * MathHelper.RADIANS_PER_DEGREE;
            head.roll = (kind == DevilKind.GHOST || kind == DevilKind.FUTURE) ? MathHelper.sin(age * 0.08f) * 0.08f : 0f;
        }
        set(part("leg_r"), c, 0);
        set(part("leg_l"), -c, 0);
        set(part("arm_r"), -c, 0);
        set(part("arm_l"), c, 0);
        set(part("leg_fl"), c, 0);
        set(part("leg_br"), c, 0);
        set(part("leg_fr"), -c, 0);
        set(part("leg_bl"), -c, 0);

        ModelPart t1 = part("tail"), t2 = part("tail2"), t3 = part("tail3");
        if (t1 != null) t1.yaw = MathHelper.sin(age * 0.3f) * 0.3f;
        if (t2 != null) { t2.yaw = MathHelper.sin(age * 0.3f + 1f) * 0.3f + 0.25f; }
        if (t3 != null) { t3.yaw = MathHelper.sin(age * 0.3f + 2f) * 0.3f - 0.25f; }
    }

    private static void set(ModelPart p, float pitch, float yaw) {
        if (p != null) { p.pitch = pitch; p.yaw = yaw; }
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        root.render(matrices, vertices, light, overlay, color);
    }
}
