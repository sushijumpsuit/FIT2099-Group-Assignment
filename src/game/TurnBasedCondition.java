// file: game/condition/TurnBasedCondition.java
package game;

import edu.monash.fit2099.engine.positions.GameMap;

public class TurnBasedCondition<T> implements Condition<T> {
    private int ticksRemaining;

    public TurnBasedCondition(int threshold) {
        this.ticksRemaining = threshold;
    }

    @Override
    public boolean test(Object gameObject, GameMap map) {
        // decrement and only return true once it hits zero
        return --ticksRemaining <= 0;
    }
}
