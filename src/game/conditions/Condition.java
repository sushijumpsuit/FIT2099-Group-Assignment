package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A non-generic condition interface for either Actor or Location checks (or both).
 *   • If actor-only, implementations ignore loc (loc will be non‐null, but they read only actor).
 *   • If location-only, implementations ignore actor (actor will be non-null, but they read only loc).
 */
public interface Condition {
    /**
     * @param actor the Actor to test (or null if this is purely a Location‐based condition)
     * @param loc   the Location to test (or null if purely Actor-based)
     * @param map   the current GameMap
     * @return true if the condition holds
     */
    boolean appliesTo(Actor actor, Location loc, GameMap map);
}
