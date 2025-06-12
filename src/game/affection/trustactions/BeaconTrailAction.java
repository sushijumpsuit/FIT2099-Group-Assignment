package game.affection.trustactions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.affection.trusteffects.LightTrailEffect;


/**
 * Gleamheart drifts one step ahead of the Farmer, leaving a LightTrailEffect behind.
 */
public class BeaconTrailAction extends Action {
    private final Actor gleam;
    private final Actor farmer;


    /**
     * Constructs a guiding movement action from Gleamheart.
     *
     * @param self   the Gleamheart actor
     * @param farmer the player to guide
     */
    public BeaconTrailAction(Actor self, Actor farmer) {

        this.gleam   = self;

        this.farmer = farmer;
    }

    /**
     * Executes the action: Gleamheart leaves a light trail and moves closer to the farmer.
     *
     * @param actor the actor executing the action
     * @param map   the current game map
     * @return result message describing the outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {

        Location selfLoc   = map.locationOf(gleam);

        Location farmerLoc = map.locationOf(farmer);

        // leave a trail
        selfLoc.addItem(new LightTrailEffect());

        // among farmer’s exits, pick the one closest to Gleamheart’s current location:
        double bestDist = Double.POSITIVE_INFINITY;

        Location bestDest = null;

        for (Exit e : farmerLoc.getExits()) {
            Location candidate = e.getDestination();
            if (!candidate.canActorEnter(gleam)) continue;

            double dx = candidate.x() - selfLoc.x();
            double dy = candidate.y() - selfLoc.y();
            double dist = Math.hypot(dx, dy);
            if (dist < bestDist) {
                bestDist = dist;
                bestDest = candidate;
            }
        }

        if (bestDest != null) {
            map.moveActor(gleam, bestDest);
            return gleam + " glows and drifts onward.";
        }

        return gleam+ " wants to guide you but cannot find a path.";
    }

    /**
     * @param actor the viewing actor
     * @return description for the game menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return gleam + " drifts onward, guiding you.";
    }
}
