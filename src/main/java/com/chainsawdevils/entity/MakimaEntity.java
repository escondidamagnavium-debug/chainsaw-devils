package com.chainsawdevils.entity;

import com.chainsawdevils.DevilKind;
import com.chainsawdevils.ModEntities;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MakimaEntity extends PathAwareEntity {
    /** Quando cada jogador recebeu a proposta (para confirmar no 2º clique). */
    private final Map<UUID, Long> proposals = new HashMap<>();

    public MakimaEntity(EntityType<? extends MakimaEntity> type, World world) {
        super(type, world);
        this.setPersistent();
        this.setCustomName(Text.literal("Makima").formatted(Formatting.DARK_RED));
        this.setCustomNameVisible(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 100.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.2);
    }

    @Override
    protected void initGoals() {
        goalSelector.add(0, new LookAtEntityGoal(this, PlayerEntity.class, 10f));
        goalSelector.add(1, new LookAroundGoal(this));
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY) || super.isInvulnerableTo(source);
    }

    @Override
    public boolean isPushable() { return false; }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (hand != Hand.MAIN_HAND) return ActionResult.PASS;
        if (getWorld().isClient) return ActionResult.SUCCESS;

        long now = getWorld().getTime();
        DevilEntity devil = DevilEntity.findDevilOf(getWorld(), player);

        if (devil != null) {
            Long last = proposals.get(player.getUuid());
            if (last != null && now - last < 400) {
                proposals.remove(player.getUuid());
                say(player, "Bom garoto... Agora você é o meu cachorrinho. Não me decepcione.");
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 6000, 1));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 6000, 0));
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 600, 0));
            } else {
                proposals.put(player.getUuid(), now);
                say(player, "Vejo que você tem um demônio ao seu lado, " + devil.getKind().displayName
                        + ". Interessante... Quer ser o meu cachorrinho? (clique em mim de novo para aceitar)");
            }
        } else {
            offerContract(player);
        }
        return ActionResult.SUCCESS;
    }

    private void offerContract(PlayerEntity player) {
        boolean waiting = !getWorld().getEntitiesByClass(DevilEntity.class,
                player.getBoundingBox().expand(32), d -> d.getOwnerUuid() == null).isEmpty();
        if (waiting) {
            say(player, "Você ainda não tem contrato, mas já há um demônio esperando por você aqui perto. Vá até ele.");
            return;
        }
        DevilKind kind = DevilKind.values()[random.nextInt(DevilKind.values().length)];
        DevilEntity devil = ModEntities.DEVILS.get(kind).create(getWorld());
        if (devil == null) return;
        Vec3d look = player.getRotationVec(1f);
        devil.refreshPositionAndAngles(player.getX() + look.x * 3, player.getY(), player.getZ() + look.z * 3,
                player.getYaw() + 180f, 0f);
        getWorld().spawnEntity(devil);

        Text price = Text.literal(kind.priceCount + "x ").append(new ItemStack(kind.priceItem).getName());
        say(player, "Você não tem um demônio... Vou te levar até um para fazer um contrato: " + kind.displayName
                + ". Ele pede " + price.getString() + ". Segure isso e clique com o botão direito nele.");
    }

    private void say(PlayerEntity p, String msg) {
        p.sendMessage(Text.literal("<Makima> ").formatted(Formatting.DARK_RED)
                .append(Text.literal(msg).formatted(Formatting.WHITE)), false);
    }
}
