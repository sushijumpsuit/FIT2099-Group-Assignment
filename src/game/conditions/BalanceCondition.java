package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.enums.Comparison;


/**
 * A Condition that compares an Actor's current rune‐balance
 * against a threshold using a Comparison operator.
 *
 * @author OH QI HEN
 */
public class BalanceCondition implements Condition<Actor> {
    private final Comparison operator;
    private final int        threshold;

    /**
     * @param operator   which Comparison to use (LESS_THAN, GREATER_OR_EQUAL, etc.)
     * @param threshold  the rune‐balance to compare against
     */
    public BalanceCondition(Comparison operator, int threshold) {
        this.operator  = operator;
        this.threshold = threshold;
    }

    @Override
    public boolean test(Actor actor, GameMap map) {
        int balance = actor.getBalance();
        return operator.comparisonTest(balance, threshold);
    }
}
