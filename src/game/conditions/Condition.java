package game.conditions;

import edu.monash.fit2099.engine.positions.GameMap;



/**
 * A functional interface representing a condition that can be tested against a subject in the game world.
 * Used to encapsulate conditional logic for game events, actions, and behaviors.
 *
 * @param <T> The type of subject being tested against (e.g., Actor, Location)
 *
 */
@FunctionalInterface
public interface Condition<T> {
    /**
     * Tests whether the condition is satisfied for the given subject.
     *
     * @param subject The subject to test the condition against
     * @param map The game map providing context for the condition
     * @return true if the condition is satisfied, false otherwise
     */
    boolean test(T subject, GameMap map);

}
