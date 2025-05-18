// file: game/condition/AdjacentCapabilityCondition.java
package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;


/**
 * Checks whether *any* adjacent ground, actor or item
 * around the given Location has the given capability.
 *
 * @author Jia Qian Chow
 *
 *
 * @param <C> the enum type for capabilities (e.g. Status)
 */
public class AdjacentCapabilityCondition<C extends Enum<C>> implements Condition<Location> {
    /** The capability to check for */
    private final C capability;

    /**
     * Constructor for AdjacentCapabilityCondition.
     *
     * @param capability The capability to look for in adjacent locations
     */

    public AdjacentCapabilityCondition(C capability) {
        this.capability = capability;
    }

    /**
     * Tests whether any adjacent entity has the specified capability.
     * Checks ground, actors, and items in all adjacent locations.
     *
     * @param here The central location to check around
     * @param map The game map
     * @return true if any adjacent entity has the capability, false otherwise
     */
    @Override
    public boolean test(Location here, GameMap map) {
        for (Exit exit : here.getExits()) {
            Location dest = exit.getDestination();

            // Check if ground has capability
            if (dest.getGround().hasCapability(capability)) {
                return true;
            }

            // Check if actor has capability
            Actor other = dest.getActor();
            if (other != null && other.hasCapability(capability)) {
                return true;
            }

            // Check if any items have capability
            for (Item item : dest.getItems()) {
                if (item.hasCapability(capability)) {
                    return true;
                }
            }
        }
        return false;
    }

}
