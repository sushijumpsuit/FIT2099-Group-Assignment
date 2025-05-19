package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.enums.Comparison;

/**
 * A Condition that reads one of the actor's integer attributes
 * (identified by an enum) and compares it against a threshold
 * using a Comparison operator.
 *
 * @author Jia Qian Chow
 *
 *
 * @param <A> the enum type you use for naming attributes, e.g. BaseActorAttributes
 */
public class AttributeCondition<A extends Enum<A>>
        implements Condition<Actor>
{
    private final A attribute;
    private final Comparison operator;
    private final int threshold;

    /**
     * @param attribute  which Actor attribute to fetch
     * @param operator   how to compare it (>, <, ==, etc.)
     * @param threshold  the number to compare against
     */
    public AttributeCondition(A attribute, Comparison operator, int threshold) {
        this.attribute  = attribute;
        this.operator   = operator;
        this.threshold  = threshold;
    }

    /**
     *
     * @param actor The subject to test the condition against
     * @param map The game map providing context for the condition
     * @return true if the Actor attribute is matching the target threshold based on input operator else return false
     */
    @Override
    public boolean test(Actor actor, GameMap map) {
        Integer value = actor.getAttribute(attribute);
        return value != null && operator.comparisonTest(value, threshold);
    }
}
