package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;

/** True if actor’s runes < threshold */
public class BalanceBelowCondition implements Condition {
    private final int threshold;
    public BalanceBelowCondition(int threshold) {
        this.threshold = threshold;
    }
    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        if (actor == null) return false;
        return actor.getBalance() < threshold;
    }
}
