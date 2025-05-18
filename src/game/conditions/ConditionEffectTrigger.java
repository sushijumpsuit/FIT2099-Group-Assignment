// file: game/condition/ConditionEffectTrigger.java
package game.conditions;

import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Effect;
import game.interfaces.Trigger;

/**
 * Wraps a Condition<T> and an Effect<T> into one interface.
 */
public class ConditionEffectTrigger<T> implements Trigger<T> {
    private final Condition<T> condition;
    private final Effect<T> effect;

    public ConditionEffectTrigger(Condition<T> condition, Effect<T> effect) {
        this.condition = condition;
        this.effect    = effect;
    }

    @Override
    public boolean test(T subject, GameMap map) {
        return condition.test(subject, map);
    }

    @Override
    public void fire(T subject) {
        effect.apply(subject);
    }
}
