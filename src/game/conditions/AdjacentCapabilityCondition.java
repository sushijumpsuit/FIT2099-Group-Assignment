package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.positions.Location;

/**
 * True if ANY adjacent tile’s ground, actor, or item
 * has the given enum‐capability.
 *
 * @param <T> any enum type (e.g. Status or Ability)
 */
public class AdjacentCapabilityCondition<T extends Enum<T>> implements Condition {
    private final T capability;

    public AdjacentCapabilityCondition(T capability) {
        this.capability = capability;
    }

    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        if (loc == null) {
            return false;
        }
        for (Exit e : loc.getExits()) {
            Location dst = e.getDestination();
            // ground
            if (dst.getGround().hasCapability(capability)) {
                return true;
            }
            // actor
            Actor other = dst.getActor();
            if (other != null && other.hasCapability(capability)) {
                return true;
            }
            // items
            for (Item item : dst.getItems()) {
                if (item.hasCapability(capability)) {
                    return true;
                }
            }
        }
        return false;
    }
}
