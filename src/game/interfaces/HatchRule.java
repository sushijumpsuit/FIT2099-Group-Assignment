package game.interfaces;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A HatchRule bundles “when to hatch” and “how to spawn the baby.”
 */
public interface HatchRule {
    /**
     * @param loc the Location containing the egg (never null)
     * @param map the GameMap
     * @return true if the egg should hatch now
     */
    boolean shouldHatch(Location loc, GameMap map);

    /**
     * Called when shouldHatch(...) is true. Spawn the “baby” here.
     * @param loc the Location containing the egg
     * @param map the GameMap
     */
    void onHatch(Location loc, GameMap map);
}
