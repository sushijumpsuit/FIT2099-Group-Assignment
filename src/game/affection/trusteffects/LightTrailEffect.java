package game.affection.trusteffects;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A fading light mote (display ‘·’). Removed next tick.
 */
public class LightTrailEffect extends Item {

    /**
     * Constructs a light trail visual item (displayed as '~').
     */
    public LightTrailEffect() {
        super("Light Trail", '~', false);
    }

    /**
     * Called each turn; the light trail fades and is removed after one turn.
     *
     * @param currentLocation the location this item currently occupies
     */
    @Override
    public void tick(Location currentLocation) {
        currentLocation.removeItem(this);
    }
}
