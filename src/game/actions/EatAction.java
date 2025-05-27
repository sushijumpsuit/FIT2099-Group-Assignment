package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Edible;

/**
 * An Action that allows an Actor to consume an Edible item.
 * This action handles the execution of eating and applies the consumption
 * effects defined by the Edible item.
 *
 * @author Jia Qian Chow
 */
public class EatAction extends Action {
    private final Edible food;

    /**
     * Constructor.
     *
     * @param food the Edible item to be consumed
     */
    public EatAction(Edible food) {
        this.food = food;
    }

    /**
     * Executes the eating action by calling the eaten method on the food.
     * This allows the food item to define its own consumption effects.
     *
     * @param actor The actor performing the action
     * @param map The game map (not used in evaluation)
     * @return A description of the eating action and its effects
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return food.eaten(actor, map);
    }

    /**
     * Returns a description of this action suitable for displaying in the menu.
     *
     * @param actor The actor performing the action
     * @return A string describing the action, e.g. "Player eats the Omen Sheep Egg"
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " eats the " + food;
    }
}
