package net.douft.testmod.item.custom;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class ChickenifierItem extends Item {

    public ChickenifierItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        World world = target.getWorld();

        if (!world.isClient) {
            ServerWorld serverWorld = (ServerWorld) world;

            // Don't turn players into chickens (optional)
            if (target instanceof PlayerEntity) {
                return super.postHit(stack, target, attacker);
            }

            var pos = target.getPos();
            float yaw = target.getYaw();
            float pitch = target.getPitch();

            // Spawn a chicken in the exact same place
            var chicken = EntityType.CHICKEN.create(world);
            if (chicken != null) {
                chicken.refreshPositionAndAngles(pos.x, pos.y, pos.z, yaw, pitch);
                chicken.setVelocity(target.getVelocity());
                world.spawnEntity(chicken);
            }

            // === PARTICLES – correct 1.21 way ===
            serverWorld.spawnParticles(ParticleTypes.EXPLOSION,
                    pos.x, pos.y + 1, pos.z,
                    20, 0.5, 0.5, 0.5, 0.1);

            serverWorld.spawnParticles(ParticleTypes.POOF,
                    pos.x, pos.y + 0.5, pos.z,
                    30, 0.3, 0.3, 0.3, 0.05);

            // === SOUNDS ===
            world.playSound(null, pos.x, pos.y, pos.z,
                    SoundEvents.ENTITY_CHICKEN_AMBIENT, SoundCategory.PLAYERS, 1.5f, 1.0f);
            world.playSound(null, pos.x, pos.y, pos.z,
                    SoundEvents.ENTITY_CHICKEN_EGG, SoundCategory.PLAYERS, 1.0f, 0.8f);
            world.playSound(null, pos.x, pos.y, pos.z,
                    SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.3f, 2.0f);

            // Remove the original mob
            target.discard();

            // Damage the Chickenifier (correct 1.21 syntax)
            if (attacker instanceof PlayerEntity player) {
                stack.damage(1, player, EquipmentSlot.MAINHAND);
            }
        }

        return true;
    }

    // Right-click → funny cluck
    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (!world.isClient) {
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_CHICKEN_HURT, SoundCategory.PLAYERS, 0.8f, 1.3f);
            user.getItemCooldownManager().set(this, 20);
        }

        return TypedActionResult.success(stack);
    }
}