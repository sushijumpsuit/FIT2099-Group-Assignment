package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.*;

/** True if actor’s HEALTH < threshold */
public class HealthBelowCondition implements Condition {
    private final int threshold;
    public HealthBelowCondition(int threshold) {
        this.threshold = threshold;
    }
    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        if (actor == null) return false;
        Integer hp = actor.getAttribute(BaseActorAttributes.HEALTH);
        return hp != null && hp < threshold;
    }
}
