package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Egg;
import game.actors.LayEgg;

/**
 * Action for laying an egg on the current location.
 * @author Jia Qian Chow
 */
public class LayEggAction extends Action {

    private final LayEgg layEggCreature;

    /**
     * Constructor.
     *
     * @param layEggCreature The creature that will lay the egg
     */
    public LayEggAction(LayEgg layEggCreature) {
        this.layEggCreature = layEggCreature;
    }

    /**
     * Executes the egg-laying action by creating an egg and placing it at the actor's location.
     *
     * @param actor The actor laying the egg
     * @param map The game map
     * @return A description of the egg-laying action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);
        Egg egg = layEggCreature.layEgg();

        location.addItem(egg);
        return (layEggCreature + "lays an " + egg);
    }

    /**
     * Returns a description of this action for display in the menu.
     * (not used in this assignment 2)
     * @param actor The actor performing the action
     * @return null as this action isn't displayed in a menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + "lays egg";
    }


}
