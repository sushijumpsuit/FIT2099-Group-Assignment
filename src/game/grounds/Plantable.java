package game.grounds;


import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import game.enums.SeedType;

/**
 * Marker interface: this Ground can be planted on.
 * Also declares how to offer PlantActions for any Seed.
 * @author Jia Qian Chow
 */
public interface Plantable {
    
    SeedType getSeedType();

    int plantCost();

    Ground plantResult();

    /**
     * Hook after planting for side-effects (e.g., seed removal, environment changes).
     * @param actor the planter
     * @param planted the new ground placed
     * @param map the game map
     */
    void afterPlant(Actor actor, Ground planted, GameMap map);
}
