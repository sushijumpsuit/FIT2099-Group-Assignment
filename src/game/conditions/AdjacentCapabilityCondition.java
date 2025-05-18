// file: game/condition/AdjacentCapabilityCondition.java
package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;


/**
 * Checks whether *any* adjacent ground, actor or item
 * around the given Location has the given capability.
 *
 * @param <C> the enum type for capabilities (e.g. Status)
 */
public class AdjacentCapabilityCondition<C extends Enum<C>> implements Condition<Location> {
    private final C capability;

    public AdjacentCapabilityCondition(C capability) {
        this.capability = capability;
    }

    @Override
    public boolean test(Location here, GameMap map) {
        for (Exit exit : here.getExits()) {
            Location dest = exit.getDestination();
            // 1) ground
            if (dest.getGround().hasCapability(capability)) {
                return true;
            }
            // 2) actor
            Actor other = dest.getActor();
            if (other != null && other.hasCapability(capability)) {
                return true;
            }
            // 3) items
            for (Item item : dest.getItems()) {
                if (item.hasCapability(capability)) {
                    return true;
                }
            }
        }
        return false;
    }


    public static <C extends Enum<C>> Condition<Actor> forActor(C capability) {
        return (actor, map) ->
                new AdjacentCapabilityCondition<>(capability)
                        .test(map.locationOf(actor), map);
    }

}
