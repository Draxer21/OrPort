package port.orespawn;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

final class CageProjectile extends ThrowableItemProjectile {
    CageProjectile(EntityType<? extends CageProjectile> type, Level level) { super(type, level); }
    CageProjectile(LivingEntity owner, ServerLevel level, ItemStack stack) { super(Creatures.PROJECTILE.get(), owner, level, stack); }
    @Override protected Item getDefaultItem() { return CritterCage.empty.get(); }
    @Override protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (!(level() instanceof ServerLevel server) || !(getItem().getItem() instanceof CritterCage cage)) return;
        ItemStack result = getItem().copyWithCount(1);
        if (cage.species != null) {
            var type = BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.parse(cage.species));
            var pos = hit instanceof BlockHitResult b ? b.getBlockPos().relative(b.getDirection()) : blockPosition();
            var released = type == null ? null : type.spawn(server, pos, EntitySpawnReason.BUCKET);
            if (released != null) {
                if (released instanceof Companion pet) pet.unpack(getItem());
                if (released instanceof WaterDragon dragon) dragon.unpack(getItem());
                if (getItem().has(DataComponents.CUSTOM_NAME)) released.setCustomName(getItem().get(DataComponents.CUSTOM_NAME));
                if (released instanceof Mob mob) mob.setPersistenceRequired();
                CritterCage.puff(server, released.getX(), released.getY() + 0.5, released.getZ());
                result = new ItemStack(CritterCage.empty.get());
            }
        } else if (hit instanceof EntityHitResult e && server.getRandom().nextFloat() < CritterCage.BASE_CHANCE) {
            // 1.7.10 EntityCage: 8 in 10 hits "close" the cage (puff and bang), then strong creatures roll again.
            CritterCage.puff(server, e.getEntity().getX(), e.getEntity().getY() + e.getEntity().getBbHeight() * 0.5, e.getEntity().getZ());
            // The Ender Dragon is hit through its body parts; the classic cage took the whole dragon (half the time).
            var target = e.getEntity() instanceof net.minecraft.world.entity.boss.enderdragon.EnderDragonPart part ? part.parentMob : e.getEntity();
            if (target instanceof Mob mob && mob.isAlive() && !mob.isVehicle() && !mob.isPassenger()
                    && !(mob instanceof TamableAnimal tamed && tamed.isTame())
                    && !(mob instanceof ClassicPartners.Partner partner && partner.owner != null)) {
                var filled = CritterCage.CAGES.get(BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).toString());
                float chance = filled == null ? 0 : CritterCage.CAPTURE_CHANCE.getOrDefault(filled.getId().getPath(), CritterCage.BASE_CHANCE);
                if (filled != null && server.getRandom().nextFloat() < chance / CritterCage.BASE_CHANCE) {
                    result = new ItemStack(filled.get());
                    if (mob instanceof Companion pet) pet.pack(result);
                    if (mob instanceof WaterDragon dragon) dragon.pack(result);
                    if (mob.hasCustomName()) result.set(DataComponents.CUSTOM_NAME,mob.getCustomName());
                    mob.discard();
                }
            }
        }
        spawnAtLocation(server,result);
        discard();
    }
}
