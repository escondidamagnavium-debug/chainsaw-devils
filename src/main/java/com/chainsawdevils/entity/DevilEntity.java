package com.chainsawdevils.entity;

import com.chainsawdevils.DevilKind;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

import java.util.UUID;

/** Demônio genérico de Chainsaw Man. O tipo (DevilKind) define stats, preço do contrato e habilidade. */
public class DevilEntity extends PathAwareEntity {
    private final DevilKind kind;
    private UUID ownerUuid;
    private int bombCooldown;

    public DevilEntity(EntityType<? extends DevilEntity> type, World world, DevilKind kind) {
        super(type, world);
        this.kind = kind;
        this.setPersistent();
        this.setCustomName(Text.literal(kind.displayName).formatted(Formatting.RED));
        this.setCustomNameVisible(true);
    }

    public static DefaultAttributeContainer.Builder createAttributes(DevilKind k) {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, k.health)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, k.speed)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, k.damage)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32.0);
    }

    public DevilKind getKind() { return kind; }
    public UUID getOwnerUuid() { return ownerUuid; }

    public PlayerEntity getOwner() {
        return ownerUuid == null ? null : getWorld().getPlayerByUuid(ownerUuid);
    }

    /** Procura o demônio contratado por um jogador (nos chunks carregados perto dele). */
    public static DevilEntity findDevilOf(World world, PlayerEntity player) {
        return world.getEntitiesByClass(DevilEntity.class, player.getBoundingBox().expand(160),
                d -> player.getUuid().equals(d.ownerUuid)).stream().findFirst().orElse(null);
    }

    @Override
    protected void initGoals() {
        goalSelector.add(0, new SwimGoal(this));
        goalSelector.add(1, new MeleeAttackGoal(this, 1.2, true));
        goalSelector.add(2, new FollowContractorGoal(this, 1.2));
        goalSelector.add(3, new WanderAroundFarGoal(this, 0.7));
        goalSelector.add(4, new LookAtEntityGoal(this, PlayerEntity.class, 8f));
        goalSelector.add(5, new LookAroundGoal(this));
    }

    // ---------- Contrato ----------
    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (hand != Hand.MAIN_HAND) return ActionResult.PASS;
        if (getWorld().isClient) return ActionResult.SUCCESS;

        if (ownerUuid != null) {
            if (ownerUuid.equals(player.getUuid())) {
                say(player, "Nosso contrato está firmado. Vamos lutar juntos.");
            } else {
                say(player, "Eu já tenho um contratante.");
            }
            return ActionResult.SUCCESS;
        }
        if (findDevilOf(getWorld(), player) != null) {
            say(player, "Você já tem um contrato com outro demônio. Ninguém serve a dois mestres.");
            return ActionResult.SUCCESS;
        }
        ItemStack held = player.getMainHandStack();
        if (held.isOf(kind.priceItem) && held.getCount() >= kind.priceCount) {
            if (!player.isCreative()) held.decrement(kind.priceCount);
            ownerUuid = player.getUuid();
            setCustomName(Text.literal(kind.displayName + " de " + player.getName().getString()).formatted(Formatting.RED));
            if (getWorld() instanceof ServerWorld sw) {
                sw.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + getHeight() / 2, getZ(), 40, 0.5, 0.6, 0.5, 0.05);
            }
            getWorld().playSound(null, getBlockPos(), SoundEvents.ENTITY_EVOKER_CAST_SPELL, SoundCategory.NEUTRAL, 1f, 0.6f);
            say(player, "Contrato firmado! A partir de agora eu sirvo você.");
        } else {
            Text price = Text.literal(kind.priceCount + "x ").append(new ItemStack(kind.priceItem).getName());
            player.sendMessage(Text.literal("[" + kind.displayName + "] ").formatted(Formatting.RED)
                    .append(Text.literal("Quer um contrato? Segure ").formatted(Formatting.WHITE))
                    .append(price.copy().formatted(Formatting.YELLOW))
                    .append(Text.literal(" e clique com o botão direito em mim.").formatted(Formatting.WHITE)), false);
        }
        return ActionResult.SUCCESS;
    }

    private void say(PlayerEntity p, String msg) {
        p.sendMessage(Text.literal("[" + kind.displayName + "] ").formatted(Formatting.RED)
                .append(Text.literal(msg).formatted(Formatting.WHITE)), false);
    }

    // ---------- Comportamento e habilidades ----------
    @Override
    public void tick() {
        super.tick();
        if (getWorld().isClient || ownerUuid == null) return;
        PlayerEntity owner = getOwner();
        if (owner == null || !owner.isAlive()) return;
        if (bombCooldown > 0) bombCooldown--;
        if (age % 10 == 0) updateTarget(owner);
        if (age % 40 == 0 && squaredDistanceTo(owner) < 32 * 32) applyAura(owner);
    }

    private void updateTarget(PlayerEntity owner) {
        LivingEntity t = getTarget();
        if (t != null && (!t.isAlive() || t == owner)) { setTarget(null); t = null; }
        if (t != null) return;
        LivingEntity cand = owner.getAttacker();
        if (cand == null || !cand.isAlive() || cand == this) cand = owner.getAttacking();
        if (cand == null || !cand.isAlive() || cand == this || cand == owner || cand instanceof DevilEntity) {
            cand = getWorld().getEntitiesByClass(HostileEntity.class, getBoundingBox().expand(12), e -> e.isAlive())
                    .stream().min((a, b) -> Double.compare(squaredDistanceTo(a), squaredDistanceTo(b))).orElse(null);
        }
        if (cand != null) setTarget(cand);
    }

    private void applyAura(PlayerEntity owner) {
        switch (kind) {
            case POCHITA -> {
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 120, 0, true, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 120, 0, true, false));
            }
            case FUTURE -> {
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, true, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.LUCK, 120, 0, true, false));
                for (HostileEntity h : getWorld().getEntitiesByClass(HostileEntity.class, getBoundingBox().expand(20), e -> true)) {
                    h.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 100, 0, true, false)); // "vê o futuro"
                }
            }
            case BOMB -> owner.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 120, 0, true, false));
            case FOX -> owner.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 120, 0, true, false));
            case GHOST -> {
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 120, 1, true, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 120, 0, true, false));
            }
            case DARKNESS -> {
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 120, 0, true, false));
                owner.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 120, 1, true, false));
            }
        }
    }

    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && !getWorld().isClient && target instanceof LivingEntity le) {
            switch (kind) {
                case POCHITA -> le.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 60, 0)); // sangramento
                case FUTURE -> le.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 100, 0));
                case BOMB -> {
                    if (bombCooldown <= 0) {
                        bombCooldown = 40;
                        getWorld().createExplosion(this, le.getX(), le.getY(), le.getZ(), 2.5f, World.ExplosionSourceType.NONE);
                    }
                }
                case FOX -> le.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 1));
                case GHOST -> le.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 100, 1));
                case DARKNESS -> {
                    le.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 0));
                    le.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 0));
                }
            }
        }
        return hit;
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if (kind == DevilKind.BOMB && source.isIn(DamageTypeTags.IS_EXPLOSION)) return true;
        return super.isInvulnerableTo(source);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        Entity attacker = source.getAttacker();
        if (ownerUuid != null && attacker != null && ownerUuid.equals(attacker.getUuid())) return false;
        return super.damage(source, amount);
    }

    // ---------- Salvar / carregar ----------
    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        if (ownerUuid != null) nbt.putUuid("Owner", ownerUuid);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        if (nbt.containsUuid("Owner")) ownerUuid = nbt.getUuid("Owner");
    }
}
