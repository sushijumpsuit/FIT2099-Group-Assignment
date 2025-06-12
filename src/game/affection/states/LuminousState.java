package game.affection.states;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.affection.TrustManager;
import game.affection.trustactions.RadiantRevealAction;


/**
 * Active whenever trust ≥ 80. On nextState, if trust < 80, transition back to CuriousState.
 * getAction(...) → RadiantRevealAction each turn (with occasional healing).
 */
public class LuminousState implements TrustState {
    private final TrustManager tm;
    private int turnCounter = 0;

    public LuminousState(TrustManager tm) {
        this.tm = tm;
    }

    @Override
    public TrustState nextState(int trust) {
        if (trust < 80) {
            return new CuriousState(tm);
        }
        return this;
    }

    @Override
    public Action getAction(Actor self, GameMap map, Actor farmer) {
        turnCounter++;
        // Every 5th turn, also heal the Farmer
        boolean needsHeal = (turnCounter % 5 == 0);
        return new RadiantRevealAction(farmer, needsHeal);
    }
}
