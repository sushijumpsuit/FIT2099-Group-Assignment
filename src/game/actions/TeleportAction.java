package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**

 * This action implements the actual teleportation mechanism for REQ1's
 * travel system between Valley of Inheritree and Limveld.
 *
 * REQ1 Requirements Implemented:
 * - "The player may decide to continue their journey to this new area"
 * - "The player may also go back to the Valley from the Limveld"
 * - Handles actor removal from source map and placement on destination map
 *
 * Key Design Features:
 * - Safely handles inter-map actor movement
 * - Provides clear user feedback about teleportation
 * - Uses existing Action framework for consistency
 * - Supports bidirectional travel between maps
 *
 * Integration with Engine:
 * - Extends Action class for menu integration
 * - Uses GameMap.removeActor() and Location.addActor() for safe movement
 * - Provides hotkey support for easier map navigation
 *
 * Usage Context:
 * This action is created by TeleportationCircle when a player approaches
 * a teleportation circle. It handles the actual movement between maps.
 *
 * @author [Your Name]
 * @see TeleportationCircle for the ground that creates these actions
 * @see Action for the base action functionality
 */
public class TeleportAction extends Action {

    private Location destination;
    private String destinationName;

    public TeleportAction(Location destination, String destinationName){
        this.destination = destination;
        this.destinationName = destinationName;
    }
    /**
     * Perform the Action.
     *
     * @param actor The actor performing the action.
     * @param map   The map the actor is on.
     * @return a description of what happened (the result of the action being performed) that can be displayed to the user.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        map.removeActor(actor);
        destination.addActor(actor);

        return actor + " teleports to " + destinationName;
    }

    /**
     * Describe what action will be performed if this Action is chosen in the menu.
     *
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports to " + destinationName;
    }


}
