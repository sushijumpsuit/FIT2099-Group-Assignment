package game.affection.trusteffects;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;


public class HeartbeatPulseEffect extends Item {
    public HeartbeatPulseEffect() {
        super("Heartbeat Pulse", '♥', false);
    }



    @Override
    public void tick(Location currentLocation) {
        currentLocation.removeItem(this);
    }
}
