package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Edible {
    String eaten(Actor eater, GameMap map);

}
