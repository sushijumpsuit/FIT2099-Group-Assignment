package game.affection.states;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.affection.TrustManager;
import game.affection.trustactions.SkitterAwayAction;

import java.util.Random;

/**
 * Active whenever trust < 50. On nextState, if trust ≥ 50, switch to CuriousState.
 * getAction(...) → SkitterAwayAction.
 */
public class FrightenedState implements TrustState {
    private final TrustManager tm;

    private final Random rand = new Random();


    /**
     * Constructs the FrightenedState with a reference to the TrustManager.
     *
     * @param tm the trust manager controlling trust level
     */
    public FrightenedState(TrustManager tm) {
        this.tm = tm;
    }


    /**
     * Evaluates whether to switch to CuriousState if trust has improved.
     *
     * @param trust the current trust level
     * @return the next appropriate state
     */
    @Override
    public TrustState nextState(int trust) {
        if (trust >= 50) {
            return new CuriousState(tm);
        }
        return this;
    }


    /**
     * Returns either a {@link SkitterAwayAction} or {@link DoNothingAction} randomly.
     *
     * @param self   the actor performing the action (Gleamheart)
     * @param map    the current game map
     * @param farmer the player actor
     * @return the selected action
     */
    @Override
    public Action getAction(Actor self, GameMap map, Actor farmer) {

        if (rand.nextDouble() < 0.1) {
            return new DoNothingAction();    // → DoNothingAction
        }

        return new SkitterAwayAction(self,farmer);
    }
}
