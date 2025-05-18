package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Reproduce;

/**
 * Action for creating a new offspring in a valid adjacent location.
 * Created by ReproduceBehaviour when conditions for reproduction are met.
 *
 * @author Jia Qian Chow
 */
public class ReproduceAction extends Action {
    private final Reproduce creature;

    /**
     * Constructor.
     *
     * @param creature The creature that will reproduce
     */
    public ReproduceAction (Reproduce creature) {
        this.creature = creature;
    }

    /**
     * Executes the reproduction action by creating an offspring and placing it
     * in a valid location adjacent to the parent.
     *
     * @param actor The actor reproducing
     * @param map The game map
     * @return A description of the reproduction action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // Check surroundings for blessed entities
        Location currentLocation = map.locationOf(actor);

        Actor offspring = creature.reproduce();

        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(offspring) && !destination.containsAnActor()) {
                destination.addActor(offspring);
                return ( actor + " gives birth to "+ offspring + " !");
            }
        }
        return("no place to give birth to a new spirit goat");
    }

    /**
     * Returns a description of this action for display in the menu.
     * (not used in Assignment 2)
     *
     * @param actor The actor performing the action
     * @return null as this action isn't displayed in a menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + "gives birth to its offspring.";
    }
}
