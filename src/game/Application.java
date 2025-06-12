package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.npcs.GoldenBeetle;
import game.actors.npcs.Guts;
import game.actors.npcs.OmenSheep;
import game.actors.Player;
import game.actors.npcs.SpiritGoat;
import game.actors.npcs.bedofchaos.BedOfChaos;
import game.actors.npcs.merchants.MerchantKale;
import game.actors.npcs.merchants.Sellen;
import game.affection.*;
import game.affection.giftbags.GiftBagEffect;
import game.affection.gifts.BloodDrop;
import game.affection.gifts.Gift;
import game.affection.gifts.HealthBread;
import game.affection.gifts.RunestoneShard;
import game.grounds.*;
import game.items.Seed;
import game.items.Talisman;
import game.utility.FancyMessage;

/**
 * The main class to setup and run the game.
 * @author Adrian Kristanto
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        // Include TeleportationCircle in ground factory
        FancyGroundFactory groundFactory = new FancyGroundFactory(new Blight(),
                new Wall(), new Floor(), new Soil(), new TeleportationCircle());

        List<String> valleyMap = Arrays.asList(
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

        GameMap valley = new GameMap("Valley of the Inheritree", groundFactory, valleyMap);
        GameMap limveld = new GameMap("Limveld", groundFactory, limveldMap);
        world.addGameMap(valley);
        world.addGameMap(limveld);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        Player player = new Player("Farmer", '@', 206, 3);
        world.addPlayer(player, valley.at(15, 10));


        player.addItemToInventory(new Seed("Inheritree Seed", new Inheritree()));
        player.addItemToInventory(new Seed("Bloodrose Seed",  new Bloodrose()));

        player.addBalance(1000);

        Sellen sellen = new Sellen();
        MerchantKale kale = new MerchantKale();
        Guts guts = new Guts();

        valley.at(15, 11).addActor(sellen);
        valley.at(15, 14).addActor(kale);
        valley.at(19, 9).addActor(guts);

        // Setup teleportation circles
        TeleportationCircle valleyPortal = new TeleportationCircle();
        TeleportationCircle limveldPortal = new TeleportationCircle();

        valley.at(17, 10).setGround(valleyPortal);
        limveld.at(5, 5).setGround(limveldPortal);

        valleyPortal.setDestination(limveld.at(2, 2), "Travel to Limveld North");
        valleyPortal.setDestination(limveld.at(5, 5), "Limveld");
        // return back to the "A"
        limveldPortal.setDestination(valley.at(17, 10), "Valley");

        // REQ1: Create creatures with different personalities
        // A2-style creatures (methodical personalities)
        SpiritGoat methodicalGoat = SpiritGoat.bornMethodical();
        OmenSheep methodicalSheep = OmenSheep.bornMethodical();
        GoldenBeetle methodicalBeetle = GoldenBeetle.bornMethodical();

        // REQ1 creatures (impulsive personalities)
        SpiritGoat impulsiveGoat = SpiritGoat.bornImpulsive();
        OmenSheep impulsiveSheep = OmenSheep.bornImpulsive();
        GoldenBeetle impulsiveBeetle = GoldenBeetle.bornImpulsive();

        // Optional: Adaptive creatures for demonstration
        SpiritGoat adaptiveGoat = SpiritGoat.bornAdaptive();

        // Place creatures in Limveld for testing
        limveld.at(3, 3).addActor(methodicalGoat);
        limveld.at(4, 4).addActor(impulsiveGoat);
        limveld.at(6, 6).addActor(methodicalSheep);
        limveld.at(7, 7).addActor(impulsiveSheep);
        limveld.at(9, 9).addActor(methodicalBeetle);
        limveld.at(10, 10).addActor(impulsiveBeetle);
        limveld.at(12, 8).addActor(adaptiveGoat);

        // REQ2 Bed Of Chaos
        BedOfChaos bedOfChaos = new BedOfChaos();
        limveld.at(5,10).addActor(bedOfChaos);

        // Game setup items
        valley.at(24, 11).addItem(new Talisman());



        HealthBread h = new HealthBread();
        RunestoneShard r = new RunestoneShard();

        BloodDrop b = new BloodDrop();

        GiftBagEffect bag = GiftBagEffect.get(player);
        for (int i = 0; i < 12; i++) {
            Gift gift;
            switch (i % 3) {
                case 0:  gift = new HealthBread();       break;
                case 1:  gift = new RunestoneShard();    break;
                default: gift = new BloodDrop();         break;
            }
            boolean accepted = bag.giveGift(gift);
            System.out.printf("Offering %-18s → %s\n",
                    gift.getName(),
                    accepted ? "accepted" : "dropped (bag full)"
            );
        }



        TrustManagerStatusEffect tm = new TrustManagerStatusEffect();


        Gleamheart gleam = new Gleamheart(player,tm);
        valley.at(15,9).addActor(gleam);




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