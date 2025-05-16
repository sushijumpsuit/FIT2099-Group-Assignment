package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;


public class AdjacentCapabilityCondition<C extends Enum<C>>
        implements Condition<Actor>
{
    private final C capability;

    public AdjacentCapabilityCondition(C capability) {
        this.capability = capability;
    }

    @Override
    public boolean test(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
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
}
