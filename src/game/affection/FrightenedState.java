package game.affection;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Active whenever trust < 50. On nextState, if trust ≥ 50, switch to CuriousState.
 * getAction(...) → SkitterAwayAction.
 */
public class FrightenedState implements TrustState {
    private final TrustManager tm;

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
        return new SkitterAwayAction(self, farmer);
    }
}
