package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface PurchaseEffect {

    void apply(Actor buyer, GameMap map);
}
