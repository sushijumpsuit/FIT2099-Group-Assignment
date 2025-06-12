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

    public FrightenedState(TrustManager tm) {
        this.tm = tm;
    }

    @Override
    public TrustState nextState(int trust) {
        if (trust >= 50) {
            return new CuriousState(tm);
        }
        return this;
    }

    @Override
    public Action getAction(Actor self, GameMap map, Actor farmer) {

        if (rand.nextDouble() < 0.1) {
            return new DoNothingAction();    // → DoNothingAction
        }

        return new SkitterAwayAction(self,farmer);
    }
}
