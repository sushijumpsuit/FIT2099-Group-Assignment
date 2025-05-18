package game.conditions;



import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A condition implementation that always returns true.
 * Default condition or fallback in conditional chains.
 * It can be used when we want an effect to always trigger without any specific condition.
 *
 * @author Jia Qian Chow
 */
public class AlwaysCondition implements Condition<Actor> {
    /**
     * Returns true regardless of the actor or map.
     * This method always succeeds, making it useful as a default condition.
     *
     * @param actor The actor being tested (not used in evaluation)
     * @param map The game map (not used in evaluation)
     * @return Always returns true
     */
    @Override public boolean test(Actor actor, GameMap map) { return true; }
}
