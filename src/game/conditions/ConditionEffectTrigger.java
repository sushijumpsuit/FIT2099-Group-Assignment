// file: game/condition/ConditionEffectTrigger.java
package game.conditions;

import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Effect;
import game.interfaces.Trigger;

/**
 * Implementation of Trigger that combines a Condition and an Effect.
 * This class bridges the gap between when something should happen (condition)
 * and what should happen (effect).
 *
 * @author Jia Qian Chow
 *
 *
 * @param <T> The type of subject this trigger operates on
 */
public class ConditionEffectTrigger<T> implements Trigger<T> {
    private final Condition<T> condition;
    private final Effect<T> effect;

    /**
     * Constructor for creating a trigger with specific condition and effect.
     *
     * @param condition The condition that determines when the trigger activates
     * @param effect The effect to apply when the trigger activates
     */
    public ConditionEffectTrigger(Condition<T> condition, Effect<T> effect) {
        this.condition = condition;
        this.effect    = effect;
    }

    /**
     * Tests if the condition is satisfied for the given subject.
     *
     * @param subject The subject to test against
     * @param map The game map providing context
     * @return true if the condition is satisfied, false otherwise
     */
    @Override
    public boolean test(T subject, GameMap map) {
        return condition.test(subject, map);
    }

    /**
     * Applies the effect to the subject.
     * This is called when the test method returns true.
     *
     * @param subject The subject to apply the effect to
     */
    @Override
    public void fire(T subject) {
        effect.apply(subject);
    }
}
