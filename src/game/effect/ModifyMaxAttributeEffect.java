package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A PurchaseEffect that changes the Actor’s *maximum* value of an attribute
 * (e.g. max HEALTH or max STAMINA).
 * @author shanwu zhang
 */
public class ModifyMaxAttributeEffect implements Effect {
    private final BaseActorAttributes attribute;
    private final ActorAttributeOperations operation;
    private final int amount;

    public ModifyMaxAttributeEffect(BaseActorAttributes attribute,
                                    ActorAttributeOperations operation,
                                    int amount) {
        this.attribute = attribute;
        this.operation = operation;
        this.amount = amount;
    }

    @Override
    public void apply(Actor actor, GameMap map) {
        actor.modifyAttributeMaximum(attribute, operation, amount);
    }
}
