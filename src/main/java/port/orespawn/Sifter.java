package port.orespawn;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * ItemSifter: 600 uses. Used on water (or on the bottom of a pond), sand, gravel, dirt or grass it sifts out an item
 * now and then, with the classic odds (1 roll in 160 for water, 1 in 60 for the rest, most rolls give nothing).
 */
final class Sifter extends Item {
    Sifter(Properties p) { super(p); }

    static void register() {
        OreSpawn.ITEMS.registerItem("sifter", Sifter::new, p -> p.stacksTo(1).durability(600));
    }

    private record Drop(int roll, int odds, String item, String fallback) {}
    private static final Drop[] WATER = {
        new Drop(0, 0, "minecraft:cod", null),
        new Drop(1, 0, "orespawn:green_fish", null),
        new Drop(2, 0, "orespawn:blue_fish", null),
        new Drop(3, 0, "orespawn:pink_fish", null),
        new Drop(4, 0, "orespawn:rock_fish", null),
        new Drop(5, 0, "orespawn:wood_fish", null),
        new Drop(6, 0, "orespawn:grey_fish", null),
        new Drop(7, 0, "minecraft:glass_bottle", null),
        new Drop(8, 0, "minecraft:iron_ingot", null),
        new Drop(9, 0, "minecraft:gold_nugget", null),
        new Drop(10, 0, "orespawn:red_heels", null),
        new Drop(11, 0, "orespawn:black_heels", null),
        new Drop(12, 0, "orespawn:slippers", null),
        new Drop(13, 0, "orespawn:boots", null),
        new Drop(14, 0, "minecraft:glass_bottle", null),
        new Drop(15, 0, "minecraft:bone", null),
        new Drop(16, 0, "minecraft:stone", null),
        new Drop(17, 0, "minecraft:bucket", null),
        new Drop(18, 0, "minecraft:water_bucket", null),
        new Drop(19, 3, "minecraft:emerald", "minecraft:gravel"),
        new Drop(20, 3, "orespawn:ruby", "minecraft:gravel"),
        new Drop(21, 3, "orespawn:amethyst", "minecraft:gravel"),
        new Drop(22, 0, "orespawn:moth_scale", null),
        new Drop(23, 0, "orespawn:uranium_nugget", null),
        new Drop(24, 0, "orespawn:titanium_nugget", null),
        new Drop(25, 2, "minecraft:diamond", "minecraft:gravel"),
        new Drop(26, 0, "minecraft:iron_ingot", null),
        new Drop(27, 0, "minecraft:gold_nugget", null),
        new Drop(28, 0, "minecraft:redstone", null),
        new Drop(29, 0, "minecraft:coal", null),
        new Drop(30, 0, "orespawn:red_heels", null),
        new Drop(31, 0, "orespawn:black_heels", null),
        new Drop(32, 0, "orespawn:slippers", null),
        new Drop(33, 0, "orespawn:boots", null),
        new Drop(34, 0, "minecraft:cod", null),
        new Drop(35, 0, "minecraft:glass_bottle", null),
        new Drop(36, 0, "minecraft:bone", null),
        new Drop(37, 0, "minecraft:stone", null),
        new Drop(38, 0, "minecraft:stone_button", null),
        new Drop(39, 0, "minecraft:bucket", null),
        new Drop(40, 0, "minecraft:water_bucket", null)};
    private static final int WATER_ROLL = 160;
    private static final Drop[] SAND = {
        new Drop(0, 0, "minecraft:iron_horse_armor", null),
        new Drop(1, 0, "minecraft:shears", null),
        new Drop(2, 0, "minecraft:carrot_on_a_stick", null),
        new Drop(3, 0, "minecraft:poisonous_potato", null),
        new Drop(4, 0, "minecraft:item_frame", null),
        new Drop(5, 0, "minecraft:bone", null),
        new Drop(6, 0, "minecraft:compass", null),
        new Drop(7, 0, "minecraft:glass_bottle", null),
        new Drop(8, 0, "minecraft:saddle", null),
        new Drop(9, 0, "minecraft:iron_helmet", null),
        new Drop(10, 0, "minecraft:iron_chestplate", null),
        new Drop(11, 0, "minecraft:iron_leggings", null),
        new Drop(12, 0, "minecraft:iron_boots", null),
        new Drop(13, 0, "minecraft:sand", null)};
    private static final int SAND_ROLL = 60;
    private static final Drop[] GRAVEL = {
        new Drop(0, 0, "minecraft:flint", null),
        new Drop(1, 0, "orespawn:salt", null),
        new Drop(2, 0, "minecraft:flint_and_steel", null),
        new Drop(3, 0, "minecraft:spider_eye", null),
        new Drop(4, 0, "minecraft:item_frame", null),
        new Drop(5, 0, "minecraft:feather", null),
        new Drop(6, 0, "minecraft:string", null),
        new Drop(7, 0, "minecraft:glass_bottle", null),
        new Drop(8, 0, "minecraft:lead", null),
        new Drop(9, 0, "minecraft:name_tag", null),
        new Drop(10, 0, "minecraft:sand", null),
        new Drop(11, 0, "minecraft:gravel", null)};
    private static final int GRAVEL_ROLL = 60;
    private static final Drop[] DIRT = {
        new Drop(0, 0, "minecraft:string", null),
        new Drop(1, 0, "orespawn:salt", null),
        new Drop(2, 0, "minecraft:shears", null),
        new Drop(3, 0, "minecraft:stick", null),
        new Drop(4, 0, "minecraft:bowl", null),
        new Drop(5, 0, "minecraft:flower_pot", null),
        new Drop(6, 0, "minecraft:painting", null),
        new Drop(7, 0, "minecraft:brick", null),
        new Drop(8, 0, "minecraft:paper", null),
        new Drop(9, 0, "minecraft:bone", null),
        new Drop(10, 0, "minecraft:glass_bottle", null),
        new Drop(11, 0, "minecraft:sand", null),
        new Drop(12, 0, "minecraft:gravel", null),
        new Drop(13, 0, "minecraft:dirt", null)};
    private static final int DIRT_ROLL = 60;
    private static final Drop[] GRASS = {
        new Drop(0, 0, "minecraft:dandelion", null),
        new Drop(1, 0, "minecraft:poppy", null),
        new Drop(2, 0, "orespawn:flower_pink", null),
        new Drop(3, 0, "orespawn:flower_blue", null),
        new Drop(4, 0, "orespawn:flower_black", null),
        new Drop(5, 0, "orespawn:flower_scary", null),
        new Drop(6, 0, "minecraft:wheat", null),
        new Drop(7, 0, "minecraft:pumpkin_seeds", null),
        new Drop(8, 0, "minecraft:melon_seeds", null),
        new Drop(9, 0, "minecraft:carrot", null),
        new Drop(10, 0, "minecraft:potato", null),
        new Drop(11, 0, "minecraft:dead_bush", null),
        new Drop(12, 0, "minecraft:gravel", null),
        new Drop(13, 0, "minecraft:dirt", null),
        new Drop(14, 0, "minecraft:grass_block", null)};
    private static final int GRASS_ROLL = 60;

    @Override public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel level)) return InteractionResult.SUCCESS;
        BlockPos pos = context.getClickedPos();
        BlockState block = level.getBlockState(pos), above = level.getBlockState(pos.above());
        Drop[] table = null;
        int roll = 0;
        if (above.is(Blocks.WATER) || block.is(Blocks.WATER)) { table = WATER; roll = WATER_ROLL; }
        else if (block.is(Blocks.SAND)) { table = SAND; roll = SAND_ROLL; }
        else if (block.is(Blocks.GRAVEL)) { table = GRAVEL; roll = GRAVEL_ROLL; }
        else if (block.is(Blocks.DIRT)) { table = DIRT; roll = DIRT_ROLL; }
        else if (block.is(Blocks.GRASS_BLOCK)) { table = GRASS; roll = GRASS_ROLL; }
        RandomSource random = level.getRandom();
        if (table != null) {
            int i = random.nextInt(roll);
            for (Drop d : table) {
                if (d.roll() != i) continue;
                String id = d.odds() > 0 && random.nextInt(d.odds()) != 1 ? d.fallback() : d.item();
                Item item = BuiltInRegistries.ITEM.getValue(Identifier.parse(id));
                double x = pos.getX() + random.nextInt(2) - random.nextInt(2) + 0.5, z = pos.getZ() + random.nextInt(2) - random.nextInt(2) + 0.5;
                level.addFreshEntity(new ItemEntity(level, x, pos.getY() + 1.1, z, new ItemStack(item)));
                break;
            }
        }
        if (context.getPlayer() != null) context.getItemInHand().hurtAndBreak(1, context.getPlayer(),
            context.getHand() == net.minecraft.world.InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
        return InteractionResult.SUCCESS;
    }
}
