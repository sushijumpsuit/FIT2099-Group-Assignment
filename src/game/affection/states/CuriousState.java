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
    private int turnCounter = 0;
    private static final int PAUSE_MIN = 3;
    private static final int PAUSE_MAX = 4;



    public CuriousState(TrustManager tm) {
        this.tm = tm;
    }

    /**
     *
     * @param trust
     * @return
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
     *
     * @param receiver
     * @param map
     * @param farmer
     * @return
     */
    @Override
    public Action getAction(Actor receiver, GameMap map, Actor farmer) {

        // Otherwise drift
        return new BeaconTrailAction(receiver,farmer);
    }
}
