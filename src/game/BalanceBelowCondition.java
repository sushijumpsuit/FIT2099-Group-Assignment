// file: game/condition/BalanceBelowCondition.java
package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/** True when actor.getBalance() < threshold. */
public class BalanceBelowCondition implements Condition<Actor>{
    private final int threshold;
    public BalanceBelowCondition(int threshold) { this.threshold = threshold; }
    @Override public boolean test(Actor actor, GameMap map) {
        return actor.getBalance() < threshold;
    }
}
