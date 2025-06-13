package game.affection.trustactions;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.affection.trusteffects.HeartbeatPulseEffect;
import game.affection.trusteffects.LightTrailEffect;


import java.util.*;

/**
 * Gleamheart flees to a random valid exit that increases distance from the Farmer,
 * leaves a LightTrailEffect behind, and has a 25% chance to leave a HeartbeatPulseEffect.
 */
public class SkitterAwayAction extends Action {

    private final Actor receiver;
    private  final Actor farmer;
    private final Random rand = new Random();


    /**
     * Constructs a fear-driven flee action.
     *
     * @param self   the fleeing actor (Gleamheart)
     * @param farmer the player actor to flee from
     */
    public SkitterAwayAction(Actor self, Actor farmer) {
        this.receiver   = self;
        this.farmer = farmer;
    }


    /**
     * Executes Gleamheart fleeing from the farmer.
     * drop effects and selects a new location that increases distance.
     *
     * @param actor the actor performing the action
     * @param map   the current game map
     * @return result message describing movement
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location selfLoc   = map.locationOf(receiver);
        Location farmerLoc = map.locationOf(farmer);

        // 1) Leave a light trail
        selfLoc.addItem(new LightTrailEffect());

        // 2) Maybe heartbeat pulse
        if (rand.nextDouble() < 0.25) {
            selfLoc.addItem(new HeartbeatPulseEffect());
        }

        // 3) Compute current squared-distance
        double dx0 = selfLoc.x() - farmerLoc.x();
        double dy0 = selfLoc.y() - farmerLoc.y();
        double currentDist2 = dx0*dx0 + dy0*dy0;

        // 4) Collect exits that increase that distance
        List<Location> candidates = new ArrayList<>();
        for (Exit e : selfLoc.getExits()) {
            Location dest = e.getDestination();
            if (!dest.canActorEnter(receiver)) continue;
            double dx = dest.x() - farmerLoc.x();
            double dy = dest.y() - farmerLoc.y();
            double dist2 = dx*dx + dy*dy;
            if (dist2 > currentDist2) {
                candidates.add(dest);
            }
        }

        if (candidates.isEmpty()) {
            return receiver + " tries to skitter but cannot move away from " + farmer + ".";
        }
        // Pick one at random
        map.moveActor(receiver, candidates.get(rand.nextInt(candidates.size())));
        return receiver + " skitters away erratically.";
    }

    /**
     * @param actor the actor viewing the action
     * @return menu description string
     */
    @Override
    public String menuDescription(Actor actor) {
        return receiver + " skitters away in fear.";
    }
}
