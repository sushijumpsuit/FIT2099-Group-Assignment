package game.interfaces;

import edu.monash.fit2099.engine.positions.GameMap;

public interface Growing {
    /**
     * Grows a new tree part and adds it to this grower
     * @return A description of what grew
     */
    String grow(GameMap map);

    int getTotalAttackBonus();
}
