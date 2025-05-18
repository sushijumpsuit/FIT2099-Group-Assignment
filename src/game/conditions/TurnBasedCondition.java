// file: game/condition/TurnBasedCondition.java
package game.conditions;

import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A condition that triggers after a specified number of turns has passed.
 * Can be configured to automatically reset after triggering.
 *
 * @author Jia Qian Chow
 *
 * @param <T> The type of object this condition evaluates
 */
public class TurnBasedCondition<T> implements Condition<T> {
    /** The initial number of ticks before the condition becomes true */
    private final int initialTicksRemaining;

    /** The current number of ticks remaining */
    private int ticksRemaining;

    /** Whether the condition should automatically reset after triggering */
    private final boolean autoReset;


    /**
     * Constructor for TurnBasedCondition with auto-reset option.
     *
     * @param threshold Number of turns before the condition becomes true
     * @param autoReset Whether to automatically reset after triggering
     */
    public TurnBasedCondition(int threshold, boolean autoReset) {

        this.initialTicksRemaining = threshold;
        this.ticksRemaining = this.initialTicksRemaining;
        this.autoReset = autoReset;
    }

    /**
     * Tests if the condition is met (counter has reached zero).
     * Decrements the counter each time it is called.
     * If autoReset is true, resets the counter after triggering.
     *
     * @param gameObject The object being tested (unused in this condition)
     * @param map The game map
     * @return true if the counter has reached zero, false otherwise
     */
    @Override
    public boolean test(Object gameObject, GameMap map) {
        // decrement and only return true once it hits zero
        if (--ticksRemaining <= 0) {
            boolean result = true;

            // If autoReset is enabled, reset the counter for next time
            if (autoReset) {
                resetTick();
            }

            return result;
        }
        return false;
    }

    /**
     * Resets the counter to its initial value.
     */
    public void resetTick() {
        this.ticksRemaining = this.initialTicksRemaining;
    }
}
