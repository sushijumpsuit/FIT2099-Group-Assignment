package game.utility;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.GoldenBeetle;
import game.actors.npcs.Guts;
import game.actors.npcs.OmenSheep;
import game.actors.Player;
import game.actors.npcs.SpiritGoat;
import game.actors.npcs.merchants.MerchantKale;
import game.actors.npcs.merchants.Sellen;
import game.grounds.*;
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
                new Wall(), new Floor(), new Soil());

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

        GameMap gameMap = new GameMap("Valley of the Inheritree", groundFactory, map);
        world.addGameMap(gameMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        Player player = new Player("Farmer", '@', 100);
        world.addPlayer(player, gameMap.at(23, 10));


        player.addItemToInventory(new Seed("Inheritree Seed", new Inheritree()));
        player.addItemToInventory(new Seed("Bloodrose Seed",  new Bloodrose()));

        player.addBalance(1000);
        // adding npcs for req3 & 4
        Sellen sellen = new Sellen();
        MerchantKale kale = new MerchantKale();
        Guts guts = new Guts();
        gameMap.at(20, 13).addActor(sellen);
        gameMap.at(19,12).addActor(kale);
        gameMap.at(19,9).addActor(guts);


        // Add a Spirit Goat (non-hostile; 50 hitpoints, symbol 'y')
        SpiritGoat goat = new SpiritGoat();
        gameMap.at(23, 14).addActor(goat);

        // Add an Omen Sheep (non-hostile; 75 hitpoints, symbol 'm')
        OmenSheep sheep = new OmenSheep();
        gameMap.at(23, 13).addActor(sheep);

        // game setup
        gameMap.at(24, 11).addItem(new Talisman());

        gameMap.at(25,13).addActor(new GoldenBeetle());

        world.run();
    }
}
