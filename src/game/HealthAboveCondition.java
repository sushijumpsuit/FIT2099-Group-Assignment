// file: game/condition/HealthAboveCondition.java
package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/**
 * True when the given Actor’s HEALTH > threshold.
 */
public class HealthAboveCondition implements Condition {
    private final int threshold;
    public HealthAboveCondition(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean test(Actor actor, GameMap map) {
        Integer hp = actor.getAttribute(BaseActorAttributes.HEALTH);
        return hp != null && hp > threshold;
    }
}

