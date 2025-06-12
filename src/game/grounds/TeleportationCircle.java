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
/**
 * Assignment 3 REQ1: Limveld Teleportation System Implementation
 *
 * This class implements the teleportation circles mentioned in REQ1 that allow
 * travel between the Valley of Inheritree and Limveld.
 *
 * REQ1 Requirements Implemented:
 * - "The player may decide to continue their journey to this new area via a
 *   teleportation circle (A) found in the Valley"
 * - "The player may also go back to the Valley from the Limveld using another
 *   teleportation circle found in the new area"
 * - "One teleportation circle may have multiple destinations"
 * - "You can assume that creatures cannot move between maps"
 *
 * Design Features:
 * - Supports multiple destinations per circle (extensible design)
 * - Only allows actors with HOSTILE_TO_ENEMY capability (Player) to teleport
 * - Uses HashMap for efficient destination lookup
 * - Integrates with existing Ground/Action system
 *
 *
 * @author shanwu zhang
 * @see TeleportAction for the actual teleportation logic
 * @see Ground for the base ground functionality
 */

public class TeleportationCircle extends Ground {
    /**
     * This map stores multiple destinations that can be accessed from this circle.
     * Key: Display name for the destination (e.g., "Limveld", "Valley of Inheritree")
     * Value: The actual Location to teleport to
     *
     */
    private Map<String, Location> destinations = new HashMap<>();
    /**
     * Constructor.
     * Sets the display character to 'A' as specified in the requirements
     *
     */
    public TeleportationCircle() {
        super('A',"Teleportation Circle");
    }

    /**
     *  Supports the extensibility requirement: "One teleportation circle may have
     *  multiple destinations"
     */

    public void setDestination(Location destination, String destinationName){
        destinations.put(destinationName, destination);
    }


    /**
     *
     * This method implements the restriction mentioned in REQ1:
     * "You can assume that creatures cannot move between maps"
     *
     * Only actors with HOSTILE_TO_ENEMY capability (the Player) can use
     * teleportation circles. This prevents NPCs and creatures from traveling
     * between maps, maintaining the REQ1 design constraint.
     *
     * REQ1 Implementation Details:
     * - Checks if actor has HOSTILE_TO_ENEMY capability (Player identification)
     * - Creates TeleportAction for each available destination
     * - Provides multiple teleportation options if multiple destinations exist
     * - Integrates with existing action menu system
     *
     * @param actor The actor attempting to use the teleportation circle
     * @param location The current location of the teleportation circle
     * @param direction The direction parameter (unused for ground actions)
     * @return ActionList containing available teleportation actions
     */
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
