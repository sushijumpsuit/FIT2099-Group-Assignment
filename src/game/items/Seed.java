

package game.items;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Plantable;
import game.enums.Status;
import game.actions.PlantAction;

/**
 * Class template for seed class
 *
 * @author Lim Teck Hong
 */
public class Seed extends Item {
    private final Plantable behavior;

    /**
     * constructor
     *
     * @param name seed name
     * @param plantable a plant
     */
    public Seed(String name, Plantable plantable) {
        super(name, '*', true);
        this.behavior = plantable;
        addCapability(Status.SEED);
        addCapability(plantable.getSeedType());
    }



    /** Offer a PlantAction when on soil. */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        if (here.getGround().hasCapability(Status.PLANTABLE_SOIL)) {
            ActionList list = new ActionList();
            list.add(new PlantAction(behavior));
            return list;
        }
        return new ActionList();
    }
}
