package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import game.enums.Status;

/**
 * Soil supports planting.
 */
public class Soil extends Ground {
    public Soil() {
        super('.', "Soil");
        addCapability(Status.PLANTABLE_SOIL);
    }
}