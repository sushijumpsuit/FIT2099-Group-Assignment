package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;
import game.enums.Status;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TeleportationCircle extends Ground {
    private Map<String, Location> destinations = new HashMap<>();
    /**
     * Constructor.
     *
     */
    public TeleportationCircle() {
        super('A',"Teleportation Circle");
    }

    /**
     *  Set the destination for the teleportation circle
     */

    public void setDestination(Location destination, String destinationName){
        destinations.put(destinationName, destination);
    }


    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions =  super.allowableActions(actor, location, direction);

        if(actor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            for (Map.Entry<String, Location> entry : destinations.entrySet()) {
                actions.add(new TeleportAction(entry.getValue(), entry.getKey()));
            }
        }

        return actions;

    }
}
