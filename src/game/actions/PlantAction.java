package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.actors.attributes.*;
import game.enums.Status;
import game.enums.SeedType;
import game.grounds.Plantable;

import java.util.List;

/**
 * This is the class that represent the plant action acted by the planter
 * @author Jia Qian Chow
 */
public class PlantAction extends Action {
    private final Plantable plantable;

    public PlantAction(Plantable plantable) {
        this.plantable = plantable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        int cost = plantable.plantCost();
        Integer stamina = actor.getAttribute(BaseActorAttributes.STAMINA);
        if (stamina == null || stamina < cost) {
            return "Not enough stamina to plant.";
        }
        actor.modifyAttribute(
                BaseActorAttributes.STAMINA,
                ActorAttributeOperations.DECREASE,
                cost
        );
        Location here = map.locationOf(actor);
        Ground planted = plantable.plantResult();
        here.setGround(planted);
        plantable.afterPlant(actor, planted, map);

        Item seedToRemove = null;
        for (Item item: actor.getItemInventory()) {
            if (item.hasCapability(Status.SEED)) {
                List<SeedType> plantTypeList = planted.findCapabilitiesByType(SeedType.class);
                List<SeedType> seedTypeList = item.findCapabilitiesByType(SeedType.class);
                if (seedTypeList.equals(plantTypeList)) {
                    seedToRemove = item;
                    break;
                }

            }
        }

        if (seedToRemove != null) actor.removeItemFromInventory(seedToRemove);
        return actor + " plants " + plantable + ".";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " plants " + plantable;
    }
}

