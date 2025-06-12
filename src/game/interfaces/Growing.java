package game.interfaces;

import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for actors that can grow and provide scaling attack bonuses.
 * This interface supports the Bed of Chaos growth system while maintaining
 * extensibility for future growing entities.
 *
 * @author Jia Qian Chow
 */
public interface Growing {
    /**
     * Implement grow logic of the growing actor
     * @return A description of growth
     */
    String grow(GameMap map);

    /**
     * Calculates total attack bonus from all growth components.
     * Used by scaling weapons to determine bonus damage.
     *
     * @return sum of all attack bonuses from growth components
     */
    int getTotalAttackBonus();
}
