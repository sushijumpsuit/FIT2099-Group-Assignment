package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;
import game.enums.Status;

public class TeleportationCircle extends Ground {
    private Location destination;
    private String destinationName;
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
        this.destination = destination;
        this.destinationName = destinationName;
    }


    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions =  super.allowableActions(actor, location, direction);

        if(destination != null && actor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new TeleportAction(destination, destinationName));
        }

        return actions;

    }
}
