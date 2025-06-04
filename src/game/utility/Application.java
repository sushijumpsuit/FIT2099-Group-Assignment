package game.utility;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.actors.npcs.GoldenBeetle;
import game.actors.npcs.Guts;
import game.actors.npcs.OmenSheep;
import game.actors.Player;
import game.actors.npcs.SpiritGoat;
import game.actors.npcs.merchants.MerchantKale;
import game.actors.npcs.merchants.Sellen;
import game.conditions.AlwaysCondition;
import game.conditions.ConditionEffectTrigger;
import game.conditions.TurnBasedCondition;
import game.grounds.*;
import game.interfaces.Effect;
import game.items.Egg;
import game.items.Seed;
import game.items.Talisman;

/**
 * The main class to setup and run the game.
 * @author Adrian Kristanto
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Blight(),
                new Wall(), new Floor(), new Soil(), new TeleportationCircle());

        List<String> map = Arrays.asList(
                "xxxx...xxxxxxxxxxxxxxxxxxxxxxx........xx",
                "xxx.....xxxxxxx..xxxxxxxxxxxxx.........x",
                "..........xxxx....xxxxxxxxxxxxxx.......x",
                "....xxx...........xxxxxxxxxxxxxxx.....xx",
                "...xxxxx...........xxxxxxxxxxxxxx.....xx",
                "...xxxxxxxxxx.......xxxxxxxx...xx......x",
                "....xxxxxxxxxx........xxxxxx...xxx......",
                "....xxxxxxxxxxx.........xxx....xxxx.....",
                "....xxxxxxxxxxx................xxxx.....",
                "...xxxx...xxxxxx.....#####.....xxx......",
                "...xxx....xxxxxxx....#___#.....xx.......",
                "..xxxx...xxxxxxxxx...#___#....xx........",
                "xxxxx...xxxxxxxxxx...##_##...xxx.......x",
                "xxxxx..xxxxxxxxxxx.........xxxxx......xx",
                "xxxxx..xxxxxxxxxxxx.......xxxxxx......xx");


        List<String> limveldMap = Arrays.asList(
                ".............xxxx",
                "..............xxx",
                "................x",
                ".................",
                "................x",
                "...............xx",
                "..............xxx",
                "..............xxx",
                "..............xxx",
                ".............xxxx",
                ".............xxxx",
                "....xxx.....xxxxx",
                "....xxxx...xxxxxx"
        );

        GameMap valley = new GameMap("Valley of the Inheritree", groundFactory, map);
        world.addGameMap(valley);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        Player player = new Player("Farmer", '@', 206
        );
        world.addPlayer(player, valley.at(15, 10));


        player.addItemToInventory(new Seed("Inheritree Seed", new Inheritree()));
        player.addItemToInventory(new Seed("Bloodrose Seed",  new Bloodrose()));

        player.addBalance(1000);

        Sellen sellen = new Sellen();
        MerchantKale kale = new MerchantKale();
        Guts guts = new Guts();
        GoldenBeetle goldenBeetle = new GoldenBeetle();

        valley.at(15, 11).addActor(sellen);
        valley.at(15,9).addActor(kale);
        valley.at(19,9).addActor(guts);
        valley.at(20, 10).addActor(goldenBeetle);

        Egg dummyEgg = new Egg("dummyEgg");

        int healthBoost = 10;

        // 1) hatch after 3 turns on the ground
        dummyEgg.addHatchRule(new ConditionEffectTrigger<>(
                new TurnBasedCondition<>(3, false),
                new Effect<>() {
                    @Override
                    public void apply(Location loc) {
                        dummyEgg.spawnBaby(loc, new OmenSheep());
                    }
                }
        ));

        // 2) eaten from inventory: +10 max HP
        dummyEgg.addEatRule(new ConditionEffectTrigger<>(
                new AlwaysCondition(),
                new Effect<>() {
                    @Override
                    public void apply(Actor eater) {
                        eater.modifyAttributeMaximum(
                                BaseActorAttributes.HEALTH,
                                ActorAttributeOperations.INCREASE,
                                healthBoost
                        );
                    }
                }
        ));

        valley.at(24,10).addItem(dummyEgg);


        // Add a Spirit Goat (non-hostile; 50 hitpoints, symbol 'y')
        SpiritGoat goat = new SpiritGoat();
        valley.at(23, 14).addActor(goat);

        // Add an Omen Sheep (non-hostile; 75 hitpoints, symbol 'm')
        OmenSheep sheep = new OmenSheep();
        valley.at(23, 13).addActor(sheep);

        // game setup
        valley.at(24, 11).addItem(new Talisman());

        // Create and add Limveld map
        GameMap limveld = new GameMap("Limveld", groundFactory, limveldMap);
        world.addGameMap(limveld);

        // Setup teleportation portals
        TeleportationCircle valleyPortal = new TeleportationCircle();
        TeleportationCircle limveldPortal = new TeleportationCircle();

        valley.at(15, 10).setGround(valleyPortal);
        limveld.at(5, 5).setGround(limveldPortal);

        valleyPortal.setDestination(limveld.at(5, 5), "Limveld");
        limveldPortal.setDestination(valley.at(25, 10), "Valley");
        world.run();

        for (String line : FancyMessage.YOU_DIED.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }


    }
}

