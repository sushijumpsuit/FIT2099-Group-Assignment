package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An EatRule bundles “when eaten” and “what effect to apply on consumption.”
 */
public interface EatRule {
    /**
     * @param eater the Actor who is eating the egg
     * @param map   the GameMap
     * @return true if this rule should fire now
     */
    boolean shouldApply(Actor eater, GameMap map);

    /**
     * Called when shouldApply(...) returned true. Implement “heal, buff, spawn, etc.” here.
     * @param eater the Actor who ate the egg
     * @param map   the GameMap
     */
    void onEat(Actor eater, GameMap map);
}
