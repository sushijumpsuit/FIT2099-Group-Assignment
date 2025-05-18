// file: game/condition/TurnBasedCondition.java
package game.conditions;

import edu.monash.fit2099.engine.positions.GameMap;

public class TurnBasedCondition<T> implements Condition<T> {
    private final int initialTicksRemaining;
    private int ticksRemaining;

    private final boolean autoReset;

    public TurnBasedCondition(int threshold, boolean autoReset) {

        this.initialTicksRemaining = threshold;
        this.ticksRemaining = this.initialTicksRemaining;
        this.autoReset = autoReset;
    }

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

    public void resetTick() {
        this.ticksRemaining = this.initialTicksRemaining;
    }
}
