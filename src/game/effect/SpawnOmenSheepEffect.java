package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actors.npcs.OmenSheep;
import game.actors.npcs.merchants.MerchantType;

/**
 *
 * This effect implements part of the Katana purchase effect when bought from Sellen:
 * "When bought from Sellen, it costs 500 Runes. Upon purchase, an Omen Sheep spawns
 * near Sellen, the Farmer recovers 10 HP, and their maximum stamina increases by 20 points."
 *
 * REQ4 Requirements Implemented:
 * - Finds Sellen on the current map
 * - Spawns Omen Sheep adjacent to Sellen (not the buyer)
 * - Uses efficient map scanning to locate Sellen
 * - Handles cases where Sellen might not be found
 *
 * Design Features:
 * - Implements PurchaseEffect interface for merchant system integration
 * - Uses capability-based merchant identification (MerchantType.SELLEN)
 * - Intelligent placement algorithm similar to SpawnGoldenBeetleEffect
 * - Creates sheep with methodical personality for consistency
 * @author Shanwu Zhang

 */
public class SpawnOmenSheepEffect implements Effect {
    /**
     * This method implements the Katana's spawning effect:
     * "an Omen Sheep spawns near Sellen"
     *
     * Spawning Algorithm:
     * 1. Create new Omen Sheep with methodical personality
     * 2. Scan entire map to find Sellen using capability check
     * 3. Once Sellen found, try adjacent locations for sheep placement
     * 4. Place sheep in first available adjacent location
     * 5. Handle edge case where Sellen not found gracefully
     *
     * REQ4 Implementation Details:
     * - Uses MerchantType.SELLEN capability for identification
     * - Scans map systematically (nested loop over X,Y ranges)
     * - Prioritizes adjacent placement over fallback options
     * - Creates sheep with consistent personality
     *
     * Performance Considerations:
     * - Map scan is O(width * height) but acceptable for game scale
     * - Early termination once Sellen is found
     * - Could be optimized with merchant registry if needed
     *
     * @param actor The actor who purchased the weapon (used for interface compliance)
     * @param map The current GameMap to search for Sellen and place sheep
     */
    @Override
    public void apply(Actor actor, GameMap map) {
        OmenSheep sheep = OmenSheep.bornMethodical();
        Actor sellen = null;
        Location sellenLoc = null;

        // 1) Find Sellen
        for (int x : map.getXRange()) {
            for (int y : map.getYRange()) {
                Location loc = map.at(x, y);
                Actor a = loc.getActor();
                if (a != null && a.hasCapability(MerchantType.SELLEN)) {
                    sellen = a;
                    sellenLoc = loc;
                    break;
                }
            }
            if (sellenLoc != null) break;
        }

        if (sellenLoc != null) {
            // 2) Place new OmenSheep adjacent
            for (Exit e : sellenLoc.getExits()) {
                Location dest = e.getDestination();
                if (dest.canActorEnter(sheep) && !dest.containsAnActor()) {
                    dest.addActor(sheep);
                    return;
                }
            }
        }
    }
}
