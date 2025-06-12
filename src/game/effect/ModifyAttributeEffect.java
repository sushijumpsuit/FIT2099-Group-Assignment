package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A PurchaseEffect that changes one of the Actor’s integer attributes
 * (e.g. HEALTH, STAMINA) by a fixed amount, either increasing or decreasing.
 * @author shanwu zhang
 */
public class ModifyAttributeEffect implements Effect {
    private final BaseActorAttributes attribute;           // e.g. BaseActorAttributes.HEALTH
    private final ActorAttributeOperations operation;      // e.g. ActorAttributeOperations.INCREASE
    private final int amount;                              // e.g. +10 or −25

    /**
     * @param attribute  Which attribute to modify (HEALTH, STAMINA, etc.)
     * @param operation  INCREASE or DECREASE
     * @param amount     How much to change by
     */
    public ModifyAttributeEffect(BaseActorAttributes attribute,
                                 ActorAttributeOperations operation,
                                 int amount) {
        this.attribute = attribute;
        this.operation = operation;
        this.amount = amount;
    }

    @Override
    public void apply(Actor actor, GameMap map) {
        // If attribute is HEALTH and we want to “heal,” you pass INCREASE and a positive amount.
        // If you want to “hurt” the actor, pass ActorAttributeOperations.DECREASE.
        actor.modifyAttribute(attribute, operation, amount);

        // If you need to modify *maximum* instead of current, you can add a boolean flag
        // or create a second constructor that calls modifyAttributeMaximum(...).
        //
        // For simplicity, you could create a subclass or add a boolean “isMax” to this class.
    }
}
