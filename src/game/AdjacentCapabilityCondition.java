package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;


public class AdjacentCapabilityCondition implements Condition {
    private final Status capability;

    public AdjacentCapabilityCondition(Status capability) {
        this.capability = capability;
    }

    @Override
    public boolean test(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        for (Exit e : here.getExits()) {
            Location dest = e.getDestination();
            // check ground
            if (dest.getGround().hasCapability(capability)) return true;
            // check actor
            Actor other = dest.getActor();
            if (other != null && other.hasCapability(capability)) return true;
            // check items on ground
            for (var item : dest.getItems()) {
                if (item.hasCapability(capability)) return true;
            }
        }
        return false;
    }
}
