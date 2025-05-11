package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

public class Egg extends Item implements Eatable {
    private final int healthBoost = 10;

    /***
     * Constructor
     */
    public Egg() {
        super("Egg", '0', true);
    }


//    @Override
//    public ActionList allowableActions(Location location) {
//        return super.allowableActions(location);
//    }

    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new EatAction(this));
        return actions;
    }

//    public Actor hatch() {
//        return null;
//    }

    @Override
    public String eaten(Actor eater) {
        // Increase max health
        eater.modifyAttributeMaximum(BaseActorAttributes.HEALTH,
                ActorAttributeOperations.INCREASE, healthBoost);

        eater.removeItemFromInventory(this);

        return eater + " eats " + this + " and gains " + healthBoost + " maximum health";
    }
}
