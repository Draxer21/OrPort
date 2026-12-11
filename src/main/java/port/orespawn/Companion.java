package port.orespawn;

import java.util.EnumSet;
import java.util.UUID;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.*;

class Companion extends BreedingCreature {
    private static final EntityDataAccessor<Boolean> RESTING = SynchedEntityData.defineId(Companion.class,EntityDataSerializers.BOOLEAN);
    UUID owner;
    Companion(EntityType<? extends PathfinderMob> type,Level level) {super(type,level);}
    static boolean supports(String name) {return switch(name){case "camarasaurus","velocityraptor","gammametroid","spyro","gazelle","hydrolisc","rubber_ducky","stinky" -> true;default -> false;};}
    private boolean hydrolisc(){return species().equals("hydrolisc");}
    private boolean gazelle(){return species().equals("gazelle");}
    /** Gazelle.getCanSpawnHere: between y 50 and 100, standing on dirt, grass or tall grass. */
    static boolean canSpawnGazelle(EntityType<Creatures.Creature> type,net.minecraft.world.level.ServerLevelAccessor level,EntitySpawnReason reason,net.minecraft.core.BlockPos pos,net.minecraft.util.RandomSource random){
        if(reason==EntitySpawnReason.SPAWNER || reason==EntitySpawnReason.COMMAND)return true;
        var ground=level.getBlockState(pos.below());
        return pos.getY()>=50 && pos.getY()<=100 && (ground.is(net.minecraft.world.level.block.Blocks.DIRT) || ground.is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK) || ground.is(net.minecraft.world.level.block.Blocks.SHORT_GRASS));
    }
    /** Tamed gazelles never take more than 10 damage at once. */
    @Override public boolean hurtServer(ServerLevel level,net.minecraft.world.damagesource.DamageSource source,float damage){
        if((gazelle() && owner!=null || hydrolisc()) && damage>10)damage=10;
        return super.hurtServer(level,source,damage);
    }
    /** Wild gazelles graze: hurt (or now and then anyway) they walk to carrots, potatoes or grass and eat them. */
    @Override protected void customServerAiStep(ServerLevel level){
        super.customServerAiStep(level);
        if(hydrolisc()){hydroliscStep(level);return;}
        if(!gazelle() || isResting())return;
        if(random.nextInt(30)==0 && getHealth()<getMaxHealth() || random.nextInt(750)==1){
            var food=ClassicCritters.nearest(this,blockPosition().above(),10,2,6,p->{
                var b=level.getBlockState(p);
                return b.is(net.minecraft.world.level.block.Blocks.CARROTS) || b.is(net.minecraft.world.level.block.Blocks.POTATOES)
                    || b.is(net.minecraft.world.level.block.Blocks.SHORT_GRASS) || b.is(net.minecraft.world.level.block.Blocks.TALL_GRASS);
            });
            if(food!=null){
                getNavigation().moveTo(food.getX(),food.getY(),food.getZ(),1);
                if(food.distSqr(blockPosition().above())<12){
                    if(level.getGameRules().get(net.minecraft.world.level.gamerules.GameRules.MOB_GRIEFING))level.destroyBlock(food,false);
                    heal(1);
                    playSound(net.minecraft.sounds.SoundEvents.PLAYER_BURP,1,random.nextFloat()*.2f+.9f);
                }
            }
        }
        if(random.nextInt(250)==1){
            var buddy=level.getEntitiesOfClass(Companion.class,getBoundingBox().inflate(16,6,16),e->e!=this && e.gazelle()).stream().min(java.util.Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
            if(buddy!=null)getNavigation().moveTo(buddy,0.5);
        }
    }
    Item food(){return switch(species()){case "gammametroid" -> Items.IRON_INGOT;case "spyro", "stinky" -> Items.BEEF;case "hydrolisc", "rubber_ducky" -> Items.COD;default -> Items.APPLE;};}
    /**
     * Hydrolisc: when hurt (or now and then) and not sitting it heads for water up to ten blocks away and heals in it;
     * tamed, it gives its own health to a hurt owner while it has more than 20.
     */
    private void hydroliscStep(ServerLevel level){
        if(random.nextInt(200)==1)setLastHurtByMob(null);
        if(!isResting() && (random.nextInt(20)==0 && getHealth()<getMaxHealth() || random.nextInt(100)==0)){
            var water=ClassicCritters.nearest(this,blockPosition().below(),10,4,5,p->level.getFluidState(p).is(net.minecraft.tags.FluidTags.WATER));
            if(water!=null){
                getNavigation().moveTo(water.getX(),water.getY()-1,water.getZ(),1);
                if(isInWater()){heal(1);playSound(net.minecraft.sounds.SoundEvents.GENERIC_SPLASH,1,random.nextFloat()*.2f+.9f);}
            }
        }
        var leader=owner==null?null:level.getPlayerByUUID(owner);
        if(leader!=null && random.nextInt(10)==0 && leader.getHealth()<leader.getMaxHealth() && getHealth()>20){leader.heal(1);setHealth(getHealth()-1);}
    }
    @Override public boolean canBreatheUnderwater(){return hydrolisc() || super.canBreatheUnderwater();}
    @Override public void aiStep(){
        super.aiStep();
        if(hydrolisc() && isInWater()){var m=getDeltaMovement();setDeltaMovement(m.x,m.y+.04,m.z);}
    }
    @Override public boolean removeWhenFarAway(double distance){return !hydrolisc() && super.removeWhenFarAway(distance);}
    @Override protected void defineSynchedData(SynchedEntityData.Builder builder){super.defineSynchedData(builder);builder.define(RESTING,false);}
    @Override public boolean isResting(){return entityData.get(RESTING);}
    void setResting(boolean resting){entityData.set(RESTING,resting);}
    @Override protected InteractionResult mobInteract(Player player,InteractionHand hand){
        ItemStack stack=player.getItemInHand(hand);
        if(player.getUUID().equals(owner) && stack.is(food()) && getHealth()<getMaxHealth()){
            if(!level().isClientSide()){stack.consume(1,player);heal(getMaxHealth());}
            return InteractionResult.SUCCESS;
        }
        if(owner==null && stack.is(food())){
            if(level() instanceof ServerLevel server){
                stack.consume(1,player);
                boolean success=random.nextInt(species().equals("gammametroid")?3:2)==0;
                if(success){owner=player.getUUID();entityData.set(RESTING,true);setTarget(null);getNavigation().stop();setPersistenceRequired();}
                server.sendParticles(success?ParticleTypes.HEART:ParticleTypes.SMOKE,getX(),getEyeY(),getZ(),7,.25,.15,.25,.02);
            }
            return InteractionResult.SUCCESS;
        }
        if(species().equals("spyro") && stack.is(Items.DIAMOND) && player.getUUID().equals(owner)){
            if(level() instanceof ServerLevel server){
                stack.consume(1,player);
                var dragon=Creatures.SPECIES.get("dragon").type().get().create(server,EntitySpawnReason.CONVERSION);
                if(dragon instanceof Companion grown){
                    grown.snapTo(getX(),getY(),getZ(),getYRot(),0);
                    grown.owner=owner;grown.setPersistenceRequired();
                    server.addFreshEntity(grown);discard();
                }
            }
            return InteractionResult.SUCCESS;
        }
        if(stack.isEmpty() && player.getUUID().equals(owner)){
            if(!level().isClientSide()){entityData.set(RESTING,!isResting());getNavigation().stop();setTarget(null);}
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player,hand);
    }
    @Override public boolean canAttack(LivingEntity other){
        if(owner!=null && (other instanceof Player || other instanceof Companion c && owner.equals(c.owner))) return false;
        return super.canAttack(other);
    }
    @Override protected void registerGoals(){
        super.registerGoals();
        goalSelector.addGoal(1,new Goal(){
            {setFlags(EnumSet.of(Flag.MOVE,Flag.LOOK,Flag.JUMP));}
            public boolean canUse(){return isResting();}
            public void start(){getNavigation().stop();}
        });
        goalSelector.addGoal(2,new Goal(){
            Player leader;
            {setFlags(EnumSet.of(Flag.MOVE));}
            public boolean canUse(){leader=owner==null?null:level().getPlayerByUUID(owner);return leader!=null && !isResting() && distanceToSqr(leader)>100;}
            public boolean canContinueToUse(){return leader!=null && leader.isAlive() && leader.level()==level() && !isResting() && distanceToSqr(leader)>4;}
            public void tick(){if(tickCount%5==0)getNavigation().moveTo(leader,1.4);}
            public void stop(){leader=null;getNavigation().stop();}
        });
        goalSelector.addGoal(4,new TemptGoal(this,1.15,Ingredient.of(food()),false));
        if(gazelle())goalSelector.addGoal(4,new AvoidEntityGoal<>(this,Player.class,12,1,2){@Override public boolean canUse(){return owner==null && super.canUse();}});
    }
    @Override protected void addAdditionalSaveData(ValueOutput out){super.addAdditionalSaveData(out);if(owner!=null)out.putString("PetOwner",owner.toString());out.putBoolean("Waiting",isResting());}
    private void restore(String id,boolean sitting){
        try{owner=id.isEmpty()?null:UUID.fromString(id);}catch(IllegalArgumentException ignored){owner=null;}
        entityData.set(RESTING,owner!=null && sitting);
        if(owner!=null)setPersistenceRequired();
    }
    @Override protected void readAdditionalSaveData(ValueInput in){super.readAdditionalSaveData(in);restore(in.getStringOr("PetOwner",""),in.getBooleanOr("Waiting",false));}
    void pack(ItemStack cage){
        if(owner!=null)CustomData.update(DataComponents.CUSTOM_DATA,cage,tag->{tag.putString("PetOwner",owner.toString());tag.putBoolean("Waiting",isResting());tag.putFloat("PetHealth",getHealth());});
    }
    void unpack(ItemStack cage){
        var data=cage.getOrDefault(DataComponents.CUSTOM_DATA,CustomData.EMPTY).copyTag();
        restore(data.getStringOr("PetOwner",""),data.getBooleanOr("Waiting",false));
        if(owner!=null)setHealth(Math.clamp(data.getFloatOr("PetHealth",getMaxHealth()),1,getMaxHealth()));
    }
    @Override protected void dropCustomDeathLoot(ServerLevel server,net.minecraft.world.damagesource.DamageSource cause,boolean recent){
        super.dropCustomDeathLoot(server,cause,recent);
        if(gazelle() && owner==null){int beef=random.nextInt(3);if(beef>0)spawnAtLocation(server,new ItemStack(Items.BEEF,beef));}
        if(owner==null || species().equals("gammametroid"))return;
        if(hydrolisc()){spawnAtLocation(server,new ItemStack(Items.COD,2+random.nextInt(5)));return;}
        if(species().equals("stinky")){spawnAtLocation(server,new ItemStack(Items.BEEF,1+random.nextInt(4)));return;}
        if(species().equals("rubber_ducky"))return;
        if(this instanceof ClassicMounts.Mount && !species().equals("ostrich"))return;
        boolean dragon=species().equals("spyro");
        spawnAtLocation(server,new ItemStack(dragon?Items.BEEF:Items.POPPY,dragon?random.nextInt(4)+1:random.nextInt(5)+2));
    }
}
