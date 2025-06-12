package game.affection.trusteffects;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A fading light mote (display ‘·’). Removed next tick.
 */
public class LightTrailEffect extends Item {
    public LightTrailEffect() {
        super("Light Trail", '~', false);
    }



    @Override
    public void tick(Location currentLocation) {
        currentLocation.removeItem(this);
    }
}
