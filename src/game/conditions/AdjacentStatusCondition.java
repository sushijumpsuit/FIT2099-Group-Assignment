package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.enums.Status;

/**
 * True if ANY adjacent tile’s ground, actor, or item has the given Status.
 * Expects loc != null; ignores actor parameter.
 */
public class AdjacentStatusCondition implements Condition {
    private final Status status;
    public AdjacentStatusCondition(Status status) {
        this.status = status;
    }
    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        if (loc == null) return false;
        for (Exit e : loc.getExits()) {
            Location dest = e.getDestination();
            // check ground
            if (dest.getGround().hasCapability(status)) {
                return true;
            }
            // check actor
            Actor other = dest.getActor();
            if (other != null && other.hasCapability(status)) {
                return true;
            }
            // check items
            for (Item item : dest.getItems()) {
                if (item.hasCapability(status)) {
                    return true;
                }
            }
        }
        return false;
    }
}
