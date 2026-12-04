package port.orespawn;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;

/** Drops of the classic bosses ported in ClassicMobs (OreSpawn 1.7.10 names in the comments). */
final class ClassicItems {
    private ClassicItems() {}

    /** "Robot Laser Charge" (ItemLaserBall): thrown by hand, or fired by the Ray Gun. */
    static final DeferredItem<Item> LASER_BALL = OreSpawn.ITEMS.registerItem("laser_ball", LaserCharge::new);

    static void register() {
        // "A Freakin' Ray Gun!" (ItemRayGun): fires Robot Laser Charges from the inventory.
        OreSpawn.ITEMS.registerItem("ray_gun", RayGun::new, p -> p.stacksTo(1).durability(1000));
        // "Attitude Adjuster" (Bertha with toolHAMMY: harvest 5, 2000 uses, efficiency 15, damage 82, enchantability 100).
        OreSpawn.ITEMS.registerSimpleItem("attitude_adjuster", p -> p.sword(new ToolMaterial(ToolMaterial.NETHERITE.incorrectBlocksForDrops(),
            2000, 15, 82, 100, net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                net.minecraft.resources.Identifier.fromNamespaceAndPath("orespawn", "repairs_ultimate"))), 3, -3f));
        // "Raw Crab Meat" (ItemPopcorn 4, 0.25).
        OreSpawn.ITEMS.registerSimpleItem("raw_crab_meat", p -> p.food(new net.minecraft.world.food.FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.25f).build()));
        for (String id : new String[]{"nightmare_scale", "sea_monster_scale", "sea_viper_tongue", "molenoid_nose", "dead_irukandji",
                "zookeeper_shard", "creeper_launcher", "experience_catcher", "experience_tree_seed", "ant_robot_kit", "spider_robot_kit"})
            OreSpawn.ITEMS.registerSimpleItem(id);
        OreSpawn.ITEMS.registerSimpleBlockItem(OreSpawn.BLOCKS.registerSimpleBlock("creeper_repellent", p -> p.strength(1f)));
    }

    static ClassicMobs.LaserBall fire(Player player, Level level, float speed) {
        var shot = new ClassicMobs.LaserBall(player, level);
        shot.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, speed, 1);
        level.addFreshEntity(shot);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.PLAYERS, 1, 1);
        return shot;
    }

    static final class LaserCharge extends Item {
        LaserCharge(Properties properties) { super(properties); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            if (level instanceof ServerLevel) fire(player, level, 1.5f);
            stack.consume(1, player);
            return InteractionResult.SUCCESS;
        }
    }

    static final class RayGun extends Item {
        RayGun(Properties properties) { super(properties); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var gun = player.getItemInHand(hand);
            ItemStack ammo = ItemStack.EMPTY;
            for (int i = 0; i < player.getInventory().getContainerSize() && ammo.isEmpty(); i++)
                if (player.getInventory().getItem(i).is(LASER_BALL.get())) ammo = player.getInventory().getItem(i);
            if (ammo.isEmpty() && !player.getAbilities().instabuild) return InteractionResult.FAIL;
            if (level instanceof ServerLevel) {
                fire(player, level, 3f);
                if (!player.getAbilities().instabuild) ammo.shrink(1);
                gun.hurtAndBreak(1, player, hand == InteractionHand.MAIN_HAND
                    ? net.minecraft.world.entity.EquipmentSlot.MAINHAND : net.minecraft.world.entity.EquipmentSlot.OFFHAND);
            }
            player.getCooldowns().addCooldown(gun, 5);
            return InteractionResult.SUCCESS;
        }
    }
}
