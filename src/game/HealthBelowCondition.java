// file: game/condition/HealthBelowCondition.java
package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/** True when actor’s HEALTH < threshold. */
public class HealthBelowCondition implements Condition<Actor> {
    private final int threshold;
    public HealthBelowCondition(int threshold) { this.threshold = threshold; }
    @Override public boolean test(Actor actor, GameMap map) {
        Integer hp = actor.getAttribute(BaseActorAttributes.HEALTH);
        return hp != null && hp < threshold;
    }
}
