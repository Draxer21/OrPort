package port.orespawn;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;

/** Drops of the classic bosses ported in ClassicMobs (OreSpawn 1.7.10 names in the comments). */
final class ClassicItems {
    private ClassicItems() {}

    /** "Robot Laser Charge" (ItemLaserBall): thrown by hand, or fired by the Ray Gun. */
    static final DeferredItem<Item> LASER_BALL = OreSpawn.ITEMS.registerItem("laser_ball", LaserCharge::new);
    /** "WaterDragon Charge" (ItemWaterBall): spat by the Water Dragon, thrown by hand. */
    static final DeferredItem<Item> WATER_BALL = OreSpawn.ITEMS.registerItem("water_ball", WaterCharge::new);

    static void register() {
        // "A Freakin' Ray Gun!" (ItemRayGun): fires Robot Laser Charges from the inventory.
        OreSpawn.ITEMS.registerItem("ray_gun", RayGun::new, p -> p.stacksTo(1).durability(1000));
        // "Raw Crab Meat" (ItemPopcorn 4, 0.25).
        OreSpawn.ITEMS.registerSimpleItem("raw_crab_meat", p -> p.food(new net.minecraft.world.food.FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.25f).build()));
        // Peacock meat (ItemPopcorn 6, 0.7 raw; 12, 1.4 cooked) and its feather.
        OreSpawn.ITEMS.registerSimpleItem("raw_peacock", p -> p.food(new net.minecraft.world.food.FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.7f).build()));
        OreSpawn.ITEMS.registerSimpleItem("cooked_peacock", p -> p.food(new net.minecraft.world.food.FoodProperties.Builder()
            .nutrition(12).saturationModifier(1.4f).build()));
        OreSpawn.ITEMS.registerSimpleItem("peacock_feather");
        // "Butter Candy" (ItemSunFish 4, 0.5), dropped by bees.
        OreSpawn.ITEMS.registerItem("butter_candy", p -> new ClassicFood.EffectFood(p, () -> java.util.List.of(
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.SPEED, 2000, 0),
                new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.JUMP_BOOST, 2000, 0))),
            p -> p.food(new net.minecraft.world.food.FoodProperties.Builder().nutrition(4).saturationModifier(0.5f).alwaysEdible().build()));
        for (String id : new String[]{"nightmare_scale", "sea_monster_scale", "sea_viper_tongue", "molenoid_nose", "dead_irukandji",
                "zookeeper_shard", "water_dragon_scale", "creeper_launcher", "experience_catcher", "experience_tree_seed"})
            OreSpawn.ITEMS.registerSimpleItem(id);
        // ItemSpiderRobotKit: "Spider Robot Kit" and "Red Ant Robot Kit" build the robot on the block they are used on.
        OreSpawn.ITEMS.registerItem("spider_robot_kit", p -> new ClassicRobots.RobotKit(p, "spider_robot"), p -> p.stacksTo(1));
        OreSpawn.ITEMS.registerItem("ant_robot_kit", p -> new ClassicRobots.RobotKit(p, "ant_robot"), p -> p.stacksTo(1));
        // "Miner's Dream" (ItemMinersDream): blasts a 64-long, 11-wide, 5-tall tunnel and lights it.
        OreSpawn.ITEMS.registerItem("miners_dream", MinersDream::new, p -> p.stacksTo(16));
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

    static final class WaterCharge extends Item {
        WaterCharge(Properties properties) { super(properties); }
        @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
            var stack = player.getItemInHand(hand);
            level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS,
                0.5f, 0.4f / (level.getRandom().nextFloat() * 0.4f + 0.8f));
            if (level instanceof ServerLevel) {
                var shot = new WaterBall(player, level);
                shot.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 1.5f, 1);
                level.addFreshEntity(shot);
            }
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
