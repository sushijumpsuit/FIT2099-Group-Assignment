package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/** 1→1 association: “things that can be cured.” */
public interface Curable {

    String cure(Actor farmer, GameMap map, String direction);

}
