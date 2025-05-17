package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class Egg extends Item implements Edible {
    private final int healthBoost;
    private Hatchable hatchResult;
    /***
     * Constructor
     */
    public Egg(String name, Hatchable hatchResult, int healthBoost) {
        super(name, '0', true);
        this.hatchResult = hatchResult;
        this.healthBoost = healthBoost;
    }

    public void hatch(Location currentLocation) {
        Display display = new Display();
        if (hatchResult != null) {
            hatchResult.hatchTo(currentLocation);
            currentLocation.removeItem(this);
            display.println("egg is hatched");
        }
    }
    @Override
    public void tick(Location currentLocation) {
        hatch(currentLocation);
    }

    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new EatAction(this));
        return actions;
    }

    @Override
    public String eaten(Actor eater, GameMap map) {
        // Increase max health
        eater.modifyAttributeMaximum(BaseActorAttributes.HEALTH,
                ActorAttributeOperations.INCREASE, healthBoost);

        eater.removeItemFromInventory(this);

        return eater + " eats " + this + " and gains " + healthBoost + " maximum health";
    }
}
