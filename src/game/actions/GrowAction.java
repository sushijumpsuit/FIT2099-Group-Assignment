package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Growing;

/**
 * Action that executes growth operations for Growing entities.
 *
 * @author Jia Qian Chow
 */

 public class GrowAction extends Action {

    /** The growing actor that will execute growth */
    private final Growing growingActor;
    private final String direction;

    /**
     * GrowAction constructor
     *
     * @param actor the Growing actor that will grow
     * @param direction direction of the growing actor from player
     */
    public GrowAction(Growing actor, String direction) {
        this.growingActor = actor;
        this.direction = direction;
    }

    /**
     * Executes growth by delegating to Growing interface.
     *
     * @param actor the actor performing action
     * @param map the game map where growth occurs
     * @return description of growth results
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return growingActor.grow(map);
    }

    /**
     * Menu description for this action.
     *
     * @param actor the actor that would perform this action
     * @return action description to be displayed on menu console
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " make " + growingActor +" at " + direction + " grow";
    }
}
