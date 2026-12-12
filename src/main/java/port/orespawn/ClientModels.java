package port.orespawn;
import java.util.function.Supplier;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid="orespawn", value=Dist.CLIENT)
public final class ClientModels {
    @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(Creatures.PROJECTILE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(Creatures.SQUID_SHOT.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(Creatures.CATER_WEB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(Creatures.ACID_SHOT.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(Creatures.LASER_BALL.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(Creatures.WATER_BALL.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(Creatures.SHOE.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ClassicRocks.THROWN_ROCK.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ClassicRocks.ICE_BALL_SHOT.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ClassicFish.LAVA_BOBBER.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ClassicFish.SUNSPOT_URCHIN_SHOT.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ClassicWeapons.ACID_BALL.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ClassicGadgets.THUNDER_BOLT.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ClassicGadgets.IRUKANDJI_ARROW_SHOT.get(), context -> new ArrowRenderer<ClassicGadgets.IrukandjiArrow, net.minecraft.client.renderer.entity.state.ArrowRenderState>(context) {
            @Override protected Identifier getTextureLocation(net.minecraft.client.renderer.entity.state.ArrowRenderState state) {
                return Identifier.withDefaultNamespace("textures/entity/projectiles/arrow.png");
            }
            @Override public net.minecraft.client.renderer.entity.state.ArrowRenderState createRenderState() {
                return new net.minecraft.client.renderer.entity.state.ArrowRenderState();
            }
        });
        event.registerEntityRenderer(Creatures.ASTEROID.get(), context -> new ThrownItemRenderer<>(context, 4.0F, true));
        bind(event,"alosaurus",Shapes::ModelAlosaurus, root -> new AlosaurusPose(root,1.5F,1f),1f);
        bind(event,"trex",Shapes::ModelTRex, root -> new TRexPose(root,1.5F,1f),1f);
        bind(event,"baryonyx",Shapes::ModelBaryonyx, root -> new BaryonyxPose(root,1.5F,1f),1f);
        bind(event,"camarasaurus",Shapes::ModelCamarasaurus, root -> new CamarasaurusPose(root,1.5F,1f),1f);
        bind(event,"pointysaurus",Shapes::ModelPointysaurus, root -> new PointysaurusPose(root,1.5F,1f),1f);
        bind(event,"cryolophosaurus",Shapes::ModelCryolophosaurus, root -> new CryolophosaurusPose(root,1.5F,0.55f),0.55f);
        bind(event,"cavefisher",Shapes::ModelCaveFisher, root -> new CaveFisherPose(root,1.0F,1f),1f);
        bind(event,"red_ant",Shapes::ModelAnt, root -> new AntModel(root),0.4f);
        bind(event,"ant",Shapes::ModelAnt, root -> new AntModel(root),0.4f);
        bind(event,"rainbow_ant",Shapes::ModelAnt, root -> new AntModel(root),0.4f);
        bind(event,"unstable_ant",Shapes::ModelAnt, root -> new AntModel(root),0.4f);
        bind(event,"bird",Shapes::ModelBird, root -> new BirdPose(root,0.6F,1f),1f);
        bind(event,"butterfly",Shapes::ModelButterfly, root -> new ButterflyPose(root,0.6F,1f),1f);
        bind(event,"gammametroid",Shapes::ModelGammaMetroid, root -> new GammaMetroidPose(root,1.0F,1f),1f);
        bind(event,"spyro",Shapes::ModelSpyro, root -> new SpyroPose(root,1.0F,1f),1f);
        bind(event,"dragonfly",Shapes::ModelDragonfly, root -> new DragonflyPose(root,1.5F,1f),1f);
        bind(event,"firefly",Shapes::ModelFirefly, root -> new FireflyPose(root,1.5F,1f),1f);
        bind(event,"mosquito",Shapes::ModelMosquito, root -> new MosquitoPose(root,1f,1f),1f);
        bind(event,"nastysaurus",Shapes::ModelNastysaurus, root -> new NastysaurusPose(root,1.5F,1f),1f);
        bind(event,"alien",Shapes::ModelAlien, root -> new AlienPose(root,0.1F,1f),1f);
        bind(event,"velocityraptor",Shapes::ModelVelocityRaptor, root -> new VelocityRaptorPose(root,1.0F,1f),1f);
        bind(event,"small_worm",Shapes::ModelWormSmall, root -> new WormSmallPose(root,1f,1f),1f);
        bind(event,"medium_worm",Shapes::ModelWormMedium, root -> new WormMediumPose(root,1f,1f),1f);
        bind(event,"large_worm",Shapes::ModelWormLarge, root -> new WormLargePose(root,1f,1f),1f);
        bind(event,"moth",Shapes::ModelButterfly, root -> new ButterflyPose(root,0.6F,1.5f),1.5f);
        bind(event,"kyuubi",Shapes::ModelKyuubi, root -> new KyuubiPose(root,1.0F,1f),1f);
        bind(event,"hercules_beetle",Shapes::ModelHerculesBeetle, root -> new HerculesBeetlePose(root,1f,1f),1f);
        bind(event,"triffid",Shapes::ModelTriffid, root -> new TriffidPose(root,1f,1f),1f);
        bind(event,"scorpion",ScorpionMesh::create, root -> new ScorpionPose(root,0.62f,false),0.75f);
        bind(event,"emperor_scorpion",EmperorScorpionMesh::create, root -> new ScorpionPose(root,0.22f,true),1.5f);
        bind(event,"basilisk",Shapes::ModelBasilisk, root -> new BasiliskPose(root,1f,1f),1f);
        bind(event,"mantis",Shapes::ModelMantis, root -> new MantisPose(root,1.0F,1f),1f);
        bind(event,"mothra",Shapes::ModelButterfly, root -> new ButterflyPose(root,0.1F,8f),8f);
        bind(event,"brutalfly",Shapes::ModelBrutalfly, root -> new BrutalflyPose(root,0.1F,12f),12f);
        bind(event,"caterkiller",CaterKillerMesh::create,CaterKillerPose::new,0.8f);
        bind(event,"jumpy_bug",JumpyBugMesh::create,JumpyBugPose::new,1f);
        bind(event,"spit_bug",SpitBugMesh::create,SpitBugPose::new,1f);
        bind(event,"vortex",VortexMesh::create,VortexPose::new,1f);
        bind(event,"beaver",Shapes::ModelBeaver, root -> new BeaverPose(root,1.0F,1f),1f);
        bind(event,"cassowary",Shapes::ModelCassowary, root -> new CassowaryPose(root,1.0F,1f),1f);
        bind(event,"termite",Shapes::ModelAnt, root -> new AntModel(root),0.4f);
        bind(event,"kraken",KrakenMesh::create,KrakenPose::new,1f);
        bind(event,"attack_squid",AttackSquidMesh::create,AttackSquidPose::new,0.9f);
        // RenderWaterDragon(new ModelWaterDragon(0.5f), 0.85f, 1.1f): drawn 1.1 times bigger, babies at half that.
        bind(event,"water_dragon",WaterDragonModel::create,WaterDragonModel.Pose::new,1.1f);
        bind(event,"dungeon_beast",DungeonBeastMesh::create,DungeonBeastPose::new,1f);
        bind(event,"crystal_cow",Shapes::ModelCow, root -> new CowPose(root),1f);
        bind(event,"redcow",Shapes::ModelCow, root -> new CowPose(root),1f);
        bind(event,"stinkbug",Shapes::ModelStinkBug, root -> new StinkBugPose(root,0.1F,1f),1f);
        bind(event,"doom_worm",Shapes::ModelWormDoom, root -> new DoomPose(root),2f);
        bind(event,"mobzilla",MobzillaMesh::create,MobzillaPose::new,2f);
        bind(event,"space_mobzilla",SpaceMobzillaMesh::create,MobzillaPose::new,2f);
        bind(event,"the_king",KingMesh::create,KingPose::new,2.1f);
        bind(event,"the_queen",QueenMesh::create,QueenPose::new,2.1f);
        bind(event,"the_prince",PrinceMesh::create,RoyalChildPose::new,1f);
        bind(event,"the_prince_teen",PrinceTeenMesh::create,root -> new PrinceGrowthPose(root,false),1f);
        bind(event,"the_prince_adult",PrinceAdultMesh::create,root -> new PrinceGrowthPose(root,true),1f);
        bind(event,"the_princess",PrincessMesh::create,RoyalChildPose::new,1f);
        bind(event,"the_princess_teen",PrincessMesh::create,RoyalChildPose::new,1.65f);
        bind(event,"the_princess_adult",PrincessMesh::create,RoyalChildPose::new,2.7f);
        bind(event,"hammerhead",ClassicMeshes::ClassicHammerhead, root -> new ClassicHammerheadPose(root,0.33F,1f),2.5f);
        bind(event,"molenoid",ClassicMeshes::ClassicMolenoid, root -> new ClassicMolenoidPose(root,0.5F,1f),1.0f);
        bind(event,"nightmare",ClassicMeshes::ClassicPitchBlack, root -> new ClassicPitchBlackPose(root,0.65F,1f),1.0f);
        bind(event,"sea_monster",ClassicMeshes::ClassicSeaMonster, root -> new ClassicSeaMonsterPose(root,0.5F,1f),1.0f);
        bind(event,"sea_viper",ClassicMeshes::ClassicSeaViper, root -> new ClassicSeaViperPose(root,0.5F,1f),1.0f);
        bind(event,"bomb_omb",ClassicMeshes::ClassicRobot1, root -> new ClassicRobot1Pose(root,2.0F,1f),1.0f);
        bind(event,"robo_pounder",ClassicMeshes::ClassicRobot2, root -> new ClassicRobot2Pose(root,1.0F,1f),1.0f);
        bind(event,"robo_gunner",ClassicMeshes::ClassicRobot3, root -> new ClassicRobot3Pose(root,1.0F,1f),0.5f);
        bind(event,"robo_warrior",ClassicMeshes::ClassicRobot4, root -> new ClassicRobot4Pose(root,1.0F,1f),1.0f);
        bind(event,"robo_sniper",ClassicMeshes::ClassicRobot5, root -> new ClassicRobot5Pose(root,1.0F,1f),1.0f);
        bind(event,"jeffery",ClassicMeshes::ClassicGiantRobot, root -> new ClassicGiantRobotPose(root,0.25F,1f),1.0f);
        bind(event,"ender_reaper",ClassicMeshes::ClassicEnderReaper, root -> new ClassicEnderReaperPose(root,0.23F,1f),1.0f);
        bind(event,"ender_knight",ClassicMeshes::ClassicEnderKnight, root -> new ClassicEnderKnightPose(root,0.21F,1f),1.0f);
        bind(event,"creeping_horror",ClassicMeshes::ClassicCreepingHorror, root -> new ClassicCreepingHorrorPose(root,1.0F,1f),0.75f);
        bind(event,"terrible_terror",ClassicMeshes::ClassicTerribleTerror, root -> new ClassicTerribleTerrorPose(root,1.0F,1f),0.75f);
        bind(event,"lurking_terror",ClassicMeshes::ClassicLurkingTerror, root -> new ClassicLurkingTerrorPose(root,1.0F,1f),0.85f);
        bind(event,"crystal_urchin",ClassicMeshes::ClassicUrchin, root -> new ClassicUrchinPose(root,1.0F,1f),1.25f);
        bind(event,"irukandji",ClassicMeshes::ClassicIrukandji, root -> new ClassicIrukandjiPose(root,1.0F,1f),0.25f);
        bind(event,"leaf_monster",ClassicMeshes::ClassicLeafMonster, root -> new ClassicLeafMonsterPose(root,1.0F,1f),1.0f);
        bind(event,"crab",ClassicMeshes::ClassicCrab, root -> new ClassicCrabPose(root,1.0F,1f),1.0f);
        // ClassicCritters: model wingspeed and render scale from each classic ClientProxy line.
        bind(event,"cricket",CricketModel::create, root -> new CricketModel.Pose(root,2.5F,0.5f),0.5f);
        bind(event,"frog",FrogModel::create, root -> new FrogModel.Pose(root,1.0F,1f),1f);
        bind(event,"coin",CoinModel::create, root -> new CoinModel.Pose(root,0.22F,0.125f),0.125f);
        bind(event,"tshirt",TshirtModel::create, root -> new TshirtModel.Pose(root,0.22F,0.33f),0.33f);
        bind(event,"cliff_racer",CliffRacerModel::create, root -> new CliffRacerModel.Pose(root,1.0F,1f),1f);
        bind(event,"goldfish",GoldFishModel::create, root -> new GoldFishModel.Pose(root,0.7F,1f),1f);
        bind(event,"flounder",FlounderModel::create, root -> new FlounderModel.Pose(root,1.0F,1f),1f);
        bind(event,"whale",WhaleModel::create, root -> new WhaleModel.Pose(root,1.0F,1f),1f);
        bind(event,"peacock",PeacockModel::create, root -> new PeacockModel.Pose(root,0.75F,1f),1f);
        bind(event,"rat",RatModel::create, root -> new RatModel.Pose(root,1.0F,0.75f),0.75f);
        bind(event,"gazelle",GazelleModel::create, root -> new GazelleModel.Pose(root,0.65F,1f),1f);
        bind(event,"gold_cow",Shapes::ModelCow, root -> new CowPose(root),1f);
        bind(event,"enchanted_cow",Shapes::ModelCow, root -> new CowPose(root),1f);
        bind(event,"chipmunk",ChipmunkModel::create, root -> new ChipmunkModel.Pose(root,1.0F,0.9f),0.9f);
        bind(event,"lizard",LizardModel::create, root -> new LizardModel.Pose(root,0.65F,1f),1f);
        bind(event,"ruby_bird",Shapes::ModelBird, root -> new BirdPose(root,0.6F,1f),1f);
        // ClassicFoes
        bind(event,"bee",BeeModel::create, root -> new BeeModel.Pose(root,2.0F,1.1f),1.1f);
        bind(event,"cloud_shark",CloudSharkModel::create, root -> new CloudSharkModel.Pose(root,1.0F,1f),1f);
        bind(event,"rotator",RotatorModel::create, root -> new RotatorModel.Pose(root,0.25F,1f),1f);
        bind(event,"skate",SkateModel::create, root -> new SkateModel.Pose(root,1.0F,0.75f),0.75f);
        bind(event,"ghost",GhostModel::create, root -> new GhostModel.Pose(root,1.0F,0.65f),0.65f);
        bind(event,"ghost_skelly",GhostSkellyModel::create, root -> new GhostSkellyModel.Pose(root,1.0F,1.05f),1.05f);
        bind(event,"fairy",FairyModel::create, root -> new FairyModel.Pose(root,1.5F,0.35f),0.35f);
        bind(event,"criminal",BandPModel::create, root -> new BandPModel.Pose(root,0.4F,1f),1f);
        bind(event,"easter_bunny",EasterBunnyModel::create, root -> new EasterBunnyModel.Pose(root,0.55F,1f),1f);
        // Classic pets, tanda 3
        bind(event,"hydrolisc",HydroliscModel::create, root -> new HydroliscModel.Pose(root,0.65F,0.65f),0.65f);
        bind(event,"rubber_ducky",RubberDuckyModel::create, root -> new RubberDuckyModel.Pose(root,1.0F,0.75f),0.75f);
        bind(event,"stinky",StinkyModel::create, root -> new StinkyModel.Pose(root,0.65F,1f),1f);
        // Classic mounts, tanda 3b
        bind(event,"ostrich",OstrichModel::create, root -> new OstrichModel.Pose(root,0.65F,1f),1f);
        bind(event,"cephadrome",CephadromeModel::create, root -> new CephadromeModel.Pose(root,0.55F,1f),1f);
        bind(event,"dragon",DragonModel::create, root -> new DragonModel.Pose(root,0.65F,1f),1f);
        bind(event,"leonopteryx",LeonModel::create, root -> new LeonModel.Pose(root,0.22F,1.75f),1.75f);
        // Classic partners, tanda 3c: ModelBiped, RenderGirlfriend/RenderBoyfriend at normal size.
        // PartnerRenderer: vanilla humanoid with held-item and armour layers (PartnerModel is kept for reference).
        partner(event,"girlfriend",skins("girlfriend",41,"bikini",18,"frogprincess"));
        partner(event,"boyfriend",skins("boyfriend",28,"swimshorts",18,"frogprince"));
        // Classic robots, tanda 3d: RenderSpiderRobot/RenderAntRobot at full size, RenderSpiderDriver with ModelSpider.
        bind(event,"spider_robot",SpiderRobotModel::create, root -> new SpiderRobotModel.Pose(root,1F,1f),1f);
        bind(event,"ant_robot",AntRobotModel::create, root -> new AntRobotModel.Pose(root,1F,1f),1f);
        bind(event,"spider_driver",SpiderDriverModel::create,SpiderDriverModel.Pose::new,1f);
        // Classic floating islands: RenderIsland/RenderIslandToo, three spinning cubes with ModelIsland.
        bind(event,"island",IslandModel::create, root -> new IslandModel.Pose(root,1F,1f),1f);
        bind(event,"island_too",IslandModel::create, root -> new IslandModel.Pose(root,1F,1f),1f);
        // Classic Elevator: RenderElevator, ten colours (Elevator1..10), wobbles when hit like a boat.
        bind(event,"hoverboard",HoverboardModel::create, root -> new HoverboardModel.Pose(root,1F,1f),1f);
    }
    private static void bind(EntityRenderersEvent.RegisterRenderers event,String id,Supplier<ModelPart> mesh,java.util.function.Function<ModelPart,EntityModel<LivingEntityRenderState>> model,float scale){
        String[] names=switch(id){
            case "alosaurus" -> new String[]{"alosaurus.png"};
            case "trex" -> new String[]{"trex.png"};
            case "baryonyx" -> new String[]{"baryonyx.png"};
            case "camarasaurus" -> new String[]{"camarasaurus.png"};
            case "pointysaurus" -> new String[]{"pointysaurus.png"};
            case "cryolophosaurus" -> new String[]{"cryolophosaurus.png"};
            case "cavefisher" -> new String[]{"cavefisher.png"};
            case "red_ant" -> new String[]{"red_ant.png"};
            case "ant" -> new String[]{"ant.png"};
            case "rainbow_ant" -> new String[]{"rainbow_ant.png"};
            case "unstable_ant" -> new String[]{"unstable_ant.png"};
            case "bird" -> new String[]{"bird1.png", "bird2.png", "bird3.png", "bird4.png", "bird5.png", "bird6.png"};
            case "butterfly" -> new String[]{"butterfly.png", "butterfly2.png", "butterfly3.png", "butterfly4.png"};
            case "gammametroid" -> new String[]{"gammametroid.png"};
            case "spyro" -> new String[]{"spyrotexture.png"};
            case "dragonfly" -> new String[]{"dragonfly.png"};
            case "firefly" -> new String[]{"firefly.png"};
            case "mosquito" -> new String[]{"mosquito.png"};
            case "nastysaurus" -> new String[]{"nastysaurus.png"};
            case "alien" -> new String[]{"alien.png"};
            case "velocityraptor" -> new String[]{"velocityraptor.png"};
            case "small_worm" -> new String[]{"wormsmalltexture.png"};
            case "medium_worm" -> new String[]{"wormmediumtexture.png"};
            case "large_worm" -> new String[]{"wormlargetexture.png"};
            case "moth" -> new String[]{"lunamoth.png", "eyemoth.png", "firemoth.png", "darkmoth.png"};
            case "kyuubi" -> new String[]{"kyuubi.png"};
            case "hercules_beetle" -> new String[]{"hercules_beetle.png"};
            case "triffid" -> new String[]{"triffid.png"};
            case "scorpion" -> new String[]{"scorpion.png"};
            case "emperor_scorpion" -> new String[]{"emperor_scorpion.png"};
            case "basilisk" -> new String[]{"basilisk.png"};
            case "mantis" -> new String[]{"mantis.png"};
            case "mothra" -> new String[]{"eyemoth.png"};
            case "brutalfly" -> new String[]{"brutalfly.png"};
            case "caterkiller" -> new String[]{"caterkiller.png"};
            case "jumpy_bug" -> new String[]{"jumpy_bug.png"};
            case "spit_bug" -> new String[]{"spit_bug.png"};
            case "vortex" -> new String[]{"vortex.png"};
            case "beaver" -> new String[]{"beaver.png"};
            case "cassowary" -> new String[]{"cassowary.png"};
            case "termite" -> new String[]{"termite.png"};
            case "kraken", "attack_squid", "water_dragon" -> new String[]{id + ".png"};
            case "dungeon_beast" -> new String[]{"dungeon_beast.png"};
            case "crystal_cow" -> new String[]{"crystal_cow.png"};
            case "redcow" -> new String[]{"red_cow.png"};
            case "stinkbug" -> new String[]{"stinkbug.png"};
            case "doom_worm" -> new String[]{"wormdoomtexture.png"};
            case "mobzilla" -> new String[]{"mobzilla.png"};
            case "space_mobzilla" -> new String[]{"space_mobzilla.png"};
            case "the_king" -> new String[]{"the_king.png"};
            case "the_queen" -> new String[]{"the_queen.png"};
            case "the_prince" -> new String[]{"the_prince.png"};
            case "the_prince_teen" -> new String[]{"the_prince_teen.png"};
            case "the_prince_adult" -> new String[]{"the_king.png"};
            case "the_princess" -> new String[]{"the_princess.png"};
            case "the_princess_teen", "the_princess_adult" -> new String[]{"the_princess.png"};
            case "hammerhead", "molenoid", "nightmare", "sea_monster", "sea_viper", "bomb_omb", "robo_pounder", "robo_gunner", "robo_warrior", "robo_sniper", "jeffery", "ender_reaper", "ender_knight", "creeping_horror", "terrible_terror", "lurking_terror", "crystal_urchin", "irukandji", "leaf_monster", "crab" -> new String[]{id + ".png"};
            case "cricket" -> new String[]{"crickettexture.png"};
            case "frog" -> new String[]{"frogtexture.png"};
            case "coin" -> new String[]{"cointexture.png"};
            case "tshirt" -> new String[]{"tshirttexture.png"};
            case "cliff_racer" -> new String[]{"cliffracertexture.png"};
            case "goldfish" -> new String[]{"goldfish.png"};
            case "flounder" -> new String[]{"floundertexture.png"};
            case "whale" -> new String[]{"whaletexture.png"};
            case "peacock" -> new String[]{"peacocktexture.png"};
            case "rat" -> new String[]{"rattexture.png"};
            case "gazelle" -> new String[]{"gazelletexture.png"};
            case "gold_cow", "enchanted_cow" -> new String[]{"gold_cow.png"};
            case "ruby_bird" -> new String[]{"bird6.png"};
            case "chipmunk" -> new String[]{"chipmunktexture.png", "chipmunktexture2.png", "chipmunktexture3.png"};
            case "lizard" -> new String[]{"lizard.png", "lizard2.png", "lizard3.png"};
            case "bee" -> new String[]{"beetexture.png"};
            case "cloud_shark" -> new String[]{"cloudshark.png"};
            case "rotator" -> new String[]{"rotatortexture.png"};
            case "skate" -> new String[]{"skatetexture.png"};
            case "ghost" -> new String[]{"ghosttexture.png"};
            case "ghost_skelly" -> new String[]{"ghostskellytexture.png"};
            case "fairy" -> new String[]{"fairytexture.png", "fairytexture2.png", "fairytexture3.png", "fairytexture4.png", "fairytexture5.png", "fairytexture6.png", "fairytexture7.png", "fairytexture8.png", "fairytexture9.png"};
            case "criminal" -> new String[]{"bandptexture.png"};
            case "easter_bunny" -> new String[]{"easterbunnytexture.png"};
            case "hydrolisc" -> new String[]{"hydrolisc.png"};
            case "ostrich" -> new String[]{"ostrichtexture.png"};
            case "cephadrome" -> new String[]{"cephadrome.png"};
            case "dragon" -> new String[]{"dragon.png", "whitedragon.png"};
            case "leonopteryx" -> new String[]{"leon.png"};
            case "rubber_ducky" -> new String[]{"rubberduckytexture.png", "evilrubberduckytexture.png"};
            case "stinky" -> java.util.stream.IntStream.rangeClosed(1, 19).mapToObj(i -> "stinkytexture" + i + ".png").toArray(String[]::new);
            case "spider_robot" -> new String[]{"spiderrobottexture.png"};
            case "ant_robot" -> new String[]{"antrobottexture.png"};
            case "spider_driver" -> new String[]{"spiderdriver.png"};
            case "island", "island_too" -> new String[]{id + ".png"};
            case "hoverboard" -> java.util.stream.IntStream.rangeClosed(1, 10).mapToObj(i -> "hoverboard" + i + ".png").toArray(String[]::new);
            case "girlfriend" -> skins("girlfriend",41,"bikini",18,"frogprincess");
            case "boyfriend" -> skins("boyfriend",28,"swimshorts",18,"frogprince");
            default -> throw new IllegalArgumentException(id);
        };
        Identifier[] skins=java.util.Arrays.stream(names).map(n -> Identifier.fromNamespaceAndPath("orespawn","textures/entity/"+n)).toArray(Identifier[]::new);
        event.registerEntityRenderer(Creatures.SPECIES.get(id).type().get(), context -> new Renderer(context,model.apply(mesh.get()),skins,scale));
    }
    @SuppressWarnings("unchecked")
    private static void partner(EntityRenderersEvent.RegisterRenderers event,String id,String[] names){
        Identifier[] skins=java.util.Arrays.stream(names).map(n -> Identifier.fromNamespaceAndPath("orespawn","textures/entity/"+n)).toArray(Identifier[]::new);
        var type=(net.minecraft.world.entity.EntityType<ClassicPartners.Partner>)(net.minecraft.world.entity.EntityType<?>)Creatures.SPECIES.get(id).type().get();
        event.registerEntityRenderer(type, context -> new PartnerRenderer(context,skins));
    }
    /** Dry outfits, then swimwear, then the two frog royals (ClassicPartners.Partner.textureIndex). */
    private static String[] skins(String dry,int dryCount,String wet,int wetCount,String royal){
        var list=new java.util.ArrayList<String>();
        for(int i=0;i<dryCount;i++)list.add(dry+i+".png");
        for(int i=0;i<wetCount;i++)list.add(wet+i+".png");
        list.add(royal+".png");list.add(royal+"2.png");
        return list.toArray(String[]::new);
    }
    private static final class Renderer extends MobRenderer<Creatures.Creature,LivingEntityRenderState,EntityModel<LivingEntityRenderState>> {
        private final Identifier[] skins;
        private final float modelScale;
        Renderer(EntityRendererProvider.Context context,EntityModel<LivingEntityRenderState> model,Identifier[] skins,float scale) {
            super(context,model,scale==0.4f ? 0 : 0.45f);
            this.skins=skins;modelScale=scale;
        }
        @Override public void extractRenderState(Creatures.Creature mob,LivingEntityRenderState raw,float tick){
            super.extractRenderState(mob,raw,tick);
            CreatureFrame state=(CreatureFrame)raw;
            state.individual=mob.getUUID().getLeastSignificantBits();
            state.attacking=mob.isAggressive() || mob.swinging;
            state.healthFraction=mob.getHealth()/mob.getMaxHealth();
            state.royalPhase=mob instanceof TheKing king ? king.royalPhase()
                : mob instanceof TheQueen queen && queen.isAscended() ? 7
                : mob.species().equals("the_princess_teen") ? 5
                : mob.species().equals("the_princess_adult") ? 6 : 0;
            state.sitting=mob.isResting();
            if(mob instanceof WaterDragon dragon)state.activity=dragon.attackMode();
            if(mob instanceof ClassicCritters.Animated animated)state.activity=animated.activity();
            state.motionY=(float)mob.getDeltaMovement().y;
            state.skin=-1;
            if(mob instanceof CannonFodder fodder){state.skin=fodder.skin();state.ri1=fodder.activated();}
            if(mob instanceof ClassicFoes.Fairy fairy)state.skin=fairy.kind();
            if(mob instanceof ClassicPets.RubberDucky ducky)state.skin=ducky.evil()?1:0;
            if(mob instanceof ClassicPets.Stinky stinky)state.skin=stinky.skin();
            state.ridden=mob.isVehicle();
            state.lspeed=(float)Math.hypot(mob.getX()-mob.xo,mob.getZ()-mob.zo);
            state.yawDelta=mob.yRotO-mob.getYRot();
            if(mob instanceof ClassicMounts.Mount mount)state.attacking=mount.attacking();
            if(mob instanceof ClassicMounts.Dragon dragon)state.skin=dragon.kind();
            if(mob instanceof ClassicRobots.Robot robot){state.legs=robot.legs;state.attacking=robot.attacking();}
            if(mob instanceof ClassicPartners.Partner partner){
                state.skin=partner.textureIndex();
                state.sitting=mob.isResting() || partner.danceSquat();
                state.rf1=mob.getAttackAnim(tick);
                state.ri1=mob.getMainHandItem().isEmpty()?0:1;
            }
            state.ghostly=mob instanceof ClassicFoes.Spook;
            if(mob instanceof Hoverboard board){state.skin=board.color()-1;state.rf1=board.hitTime(tick);state.rf2=board.damageTaken(tick);state.ri1=board.forward();}
            if(mob instanceof DoomWorm worm){
                if(state.trail==null)state.trail=new float[100][3];
                double yaw=Math.toRadians(mob.yBodyRot),cs=Math.cos(yaw),sn=Math.sin(yaw);
                for(int i=0;i<100;i++){
                    var delta=worm.segment(i).subtract(worm.position());
                    state.trail[i][0]=(float)(-8*(delta.x*cs+delta.z*sn));
                    state.trail[i][1]=(float)(-8*delta.y);
                    state.trail[i][2]=(float)(8*(delta.x*sn-delta.z*cs));
                }
            }
            state.scale*=modelScale;
            if ((mob instanceof CrystalCow || mob instanceof WaterDragon || mob instanceof ClassicCritters.Amphibian || mob instanceof ClassicCritters.Peacock
                    || mob instanceof CannonFodder || mob.species().equals("gazelle") || mob.species().equals("gold_cow") || mob.species().equals("enchanted_cow") || mob instanceof ClassicFoes.EasterBunny || mob.species().equals("hydrolisc") || mob instanceof ClassicPets.RubberDucky || mob instanceof ClassicMounts.Ostrich) && mob.isBaby()) state.scale *= state.ageScale;
        }
        @Override public LivingEntityRenderState createRenderState(){return new CreatureFrame();}
        @Override protected int getModelTint(LivingEntityRenderState raw){
            if(((CreatureFrame)raw).ghostly)return 0x40bfbfbf; // the classic ghosts: colour 0.75, alpha 0.25
            return switch (((CreatureFrame)raw).royalPhase) {
                case 2 -> 0xffb9c8d4; // metallic plates
                case 3 -> 0xff70dfff; // crystalline shell
                case 4 -> 0xff9054b2; // obsidian core
                case 5 -> 0xffeac5ef; // young royal plumage
                case 6 -> 0xffffa9d5; // mature royal plumage
                case 7 -> 0xffff78bd; // ultimate queen
                default -> -1;
            };
        }
        @Override protected int getBlockLightLevel(Creatures.Creature mob,net.minecraft.core.BlockPos pos){
            if(mob instanceof ClassicFoes.Fairy fairy && fairy.glowing())return 15; // the classic lit the body full bright while blinking
            return mob.species().equals("firefly") ? 15 : super.getBlockLightLevel(mob,pos);
        }
        @Override protected net.minecraft.world.phys.AABB getBoundingBoxForCulling(Creatures.Creature mob){
            var bounds=super.getBoundingBoxForCulling(mob);
            if(mob instanceof CaterKiller) bounds=bounds.inflate(4,2,4);
            if(mob instanceof ClassicRobots.Robot robot) bounds=bounds.inflate(robot instanceof ClassicRobots.AntRobot?6:16,robot instanceof ClassicRobots.AntRobot?4:8,robot instanceof ClassicRobots.AntRobot?6:16);
            if(mob instanceof DoomWorm worm)for(int i=0;i<100;i+=2)bounds=bounds.minmax(new net.minecraft.world.phys.AABB(worm.segment(i),worm.segment(i)).inflate(3));
            return bounds;
        }
        @Override public Identifier getTextureLocation(LivingEntityRenderState raw){if(((CreatureFrame)raw).skin>=0)return skins[Math.min(((CreatureFrame)raw).skin,skins.length-1)];return skins[Math.floorMod(((CreatureFrame)raw).individual,skins.length)];}
    }
}
