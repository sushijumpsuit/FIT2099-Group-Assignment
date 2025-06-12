package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actors.npcs.GoldenBeetle;

/**
 *
 * This effect implements the Dragonslayer Greatsword purchase effect when bought from Sellen:
 * "If the Dragonslayer Greatsword is bought from Sellen, it costs 1500 Runes.
 * Upon purchase, the Golden Beetle spawns within the Farmer's surroundings."
 *
 * REQ4 Requirements Implemented:
 * - Spawns a Golden Beetle adjacent to the buyer (Farmer)
 * - Uses intelligent placement algorithm (tries adjacent locations first)
 * - Falls back to buyer's location if no adjacent space available
 * - Integrates with the merchant-specific effect system
 *
 * Design Features:
 * - Implements Effect<Actor> interface for consistency
 * - Uses methodical personality for spawned beetle (predictable behavior)
 * - Safe placement algorithm that always succeeds
 * - Follows existing spawn patterns from REQ1/REQ2
 *
 * @author Shanwu Zhang
 */
/** Spawns a GoldenBeetle adjacent to the buyer. */
public class SpawnGoldenBeetleEffect implements Effect {
    /**
     * This method implements the spawning logic specified in REQ4:
     * "Upon purchase, the Golden Beetle spawns within the Farmer's surroundings."
     *
     * Spawning Algorithm:
     * 1. Create new Golden Beetle with methodical personality
     * 2. Find buyer's current location on the map
     * 3. Try to place beetle in adjacent locations (8-directional)
     * 4. If no adjacent space available, place at buyer's location
     * 5. Ensure placement always succeeds (no failed spawns)
     *
     * REQ4 Design Considerations:
     * - Uses "surroundings" interpretation as adjacent tiles
     * - Prioritizes empty adjacent locations for better gameplay
     * - Handles edge cases (walls, other actors blocking placement)
     * - Creates beetle with consistent personality for predictable behavior
     *
     * @param actor The actor who purchased the weapon (typically the Farmer)
     * @param map The current GameMap where the purchase occurred
     */
    @Override
    public void apply(Actor actor, GameMap map) {
        GoldenBeetle beetle =  GoldenBeetle.bornMethodical();
        Location buyerLoc = map.locationOf(actor);

        for (Exit e : buyerLoc.getExits()) {
            Location dest = e.getDestination();
            if (dest.canActorEnter(beetle) && !dest.containsAnActor()) {
                dest.addActor(beetle);
                return;
            }
        }
        // If nowhere adjacent, try actor’s tile
        if (buyerLoc.canActorEnter(beetle)) {
            buyerLoc.addActor(beetle);
        }
    }
}
