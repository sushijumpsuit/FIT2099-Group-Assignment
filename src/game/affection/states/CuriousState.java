package game.affection.states;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.affection.TrustManager;
import game.affection.trustactions.BeaconTrailAction;

/**
 * Active whenever 50 ≤ trust < 80. On nextState, switch if trust out of [50,80).
 * getAction(...) → BeaconTrailAction (guide the Farmer).
 */
public class CuriousState implements TrustState {
    private final TrustManager tm;


    public CuriousState(TrustManager tm) {
        this.tm = tm;
    }

    /**
     * Evaluates trust to determine the next appropriate state.
     *
     * @param trust the current trust value
     * @return the next state, possibly a new one
     */
    @Override
    public TrustState nextState(int trust) {
        if (trust < 20) {
            return new FrightenedState(tm);
        }
        if (trust >= 80) {
            return new LuminousState(tm);
        }
        return this;
    }

    /**
     * Returns the {@link BeaconTrailAction} that guides the farmer each turn.
     *
     * @param receiver the actor performing the action (Gleamheart)
     * @param map      the current game map
     * @param farmer   the player actor
     * @return the action to perform
     */
    @Override
    public Action getAction(Actor receiver, GameMap map, Actor farmer) {

        // Otherwise drift
        return new BeaconTrailAction(receiver,farmer);
    }
}
