package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for effects that occur when an item is purchased.
 * Allows for flexible definition of various purchase effects.
 *
 * @author Shanwu Zhang
 */
public interface PurchaseEffect {
    /**
     * Applies the purchase effect to the buyer.
     *
     * @param buyer The actor buying the item
     * @param map The current game map
     */
    void apply(Actor buyer, GameMap map);
}