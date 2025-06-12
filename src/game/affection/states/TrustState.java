package game.affection.states;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 *
 */
public interface TrustState {
    /**
     *
     * @param trust
     * @return
     */
    TrustState nextState(int trust);

    /**
     *
     * @param receiver
     * @param map
     * @param farmer
     * @return
     */
    Action getAction(Actor receiver, GameMap map,Actor farmer);
}
