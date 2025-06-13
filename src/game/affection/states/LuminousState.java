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


    /**
     * Returns to CuriousState if trust drops below 80.
     *
     * @param trust the current trust level
     * @return the next state
     */
    @Override
    public TrustState nextState(int trust) {
        if (trust < 80) {
            return new CuriousState(tm);
        }
        return this;
    }


    /**
     * Performs a {@link RadiantRevealAction}, with healing every 5 turns.
     *
     * @param self   the actor performing the action (Gleamheart)
     * @param map    the current game map
     * @param farmer the player actor
     * @return the selected action
     */
    @Override
    public Action getAction(Actor self, GameMap map, Actor farmer) {
        turnCounter++;
        // Every 5th turn, also heal the Farmer
        boolean needsHeal = (turnCounter % 5 == 0);
        return new RadiantRevealAction(farmer, needsHeal);
    }
}
