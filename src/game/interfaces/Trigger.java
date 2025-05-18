// file: game/condition/Trigger.java
package game.interfaces;

import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents a trigger mechanism that combines condition testing and effect execution.
 * Triggers know both when to activate (test) and what to do when activated (fire).
 *
 * @author Jia Qian Chow
 *
 *
 * @param <T> The type of subject this trigger operates on (e.g., Actor, Location)
 */
public interface Trigger<T> {
    /**
     * Tests whether the trigger's condition is satisfied for the given subject.
     *
     * @param subject The subject to test
     * @param map The game map providing context
     * @return true if the trigger should fire, false otherwise
     */
    boolean test(T subject, GameMap map);

    /**
     * Executes the effect associated with this trigger.
     * Should be called when test() returns true.
     *
     * @param subject The subject to apply the effect to
     */
    void    fire(T subject);
}
