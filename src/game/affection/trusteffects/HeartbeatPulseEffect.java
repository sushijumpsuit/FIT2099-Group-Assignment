package game.affection.trusteffects;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;


public class HeartbeatPulseEffect extends Item {


    /**
     * Constructs a heartbeat pulse visual effect (displayed as '♥').
     */
    public HeartbeatPulseEffect() {
        super("Heartbeat Pulse", '♥', false);
    }


    /**
     * Removes this pulse from the map on the next tick.
     *
     * @param currentLocation the location where the effect was placed
     */
    @Override
    public void tick(Location currentLocation) {
        currentLocation.removeItem(this);
    }
}
