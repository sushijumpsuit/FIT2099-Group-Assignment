// file: game/conditions/TurnBasedCondition.java
package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;

/**
 * Becomes true once its internal tick counter hits zero.
 * Each appliesTo(...) call decrements the counter. If autoReset is true,
 * the counter immediately resets after firing.
 */
public class TurnBasedCondition implements Condition {
    private final int initialTicks;
    private int ticksRemaining;
    private final boolean autoReset;

    public TurnBasedCondition(int threshold, boolean autoReset) {
        this.initialTicks = threshold;
        this.ticksRemaining = threshold;
        this.autoReset = autoReset;
    }

    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        if (--ticksRemaining <= 0) {
            if (autoReset) {
                ticksRemaining = initialTicks;
            }
            return true;
        }
        return false;
    }
}
