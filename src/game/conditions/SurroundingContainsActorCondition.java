package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

/**
 * A condition depends on whether there is an actor in surrounding 8 tiles
 */
public class SurroundingContainsActorCondition implements Condition{

    /**
     * Check if the condition applies to the actor to test
     *
     * @param actor the Actor to test (or null if this is purely a Location‐based condition)
     * @param loc   the Location to test (or null if purely Actor-based)
     * @param map   the current GameMap
     * @return true if there is other actor detected in surrounding of the actor, otherwise false
     */
    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        List<Exit> surrounding = loc.getExits();
        for (Exit e: surrounding) {
            if (e.getDestination().containsAnActor()) {
                return true;
            }
        }
        return false;
    }
}
