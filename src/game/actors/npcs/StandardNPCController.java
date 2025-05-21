package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Map;
import java.util.TreeMap;

/**
 * Chains zero-or-more NPCControllers in priority order, using a TreeMap for
 * automatic priority sorting. Lower priority numbers are executed first.
 */
public class StandardNPCController implements NPCController {
    private final Map<Integer, Behaviour> controllers;

    /**
     * Constructor that initializes an empty controller map
     */
    public StandardNPCController() {
        this.controllers = new TreeMap<>();
    }

    /**
     * Adds a controller with a specified priority
     *
     * @param priority the execution priority (lower numbers execute first)
     * @param controller the controller to add
     * @return this instance for method chaining
     */
    public StandardNPCController addController(int priority, Behaviour controller) {
        controllers.put(priority, controller);
        return this;
    }

    @Override
    public Action getAction(Actor actor, GameMap map) {
        // TreeMap guarantees iteration in ascending key order
        for (Behaviour controller : controllers.values()) {
            Action action = controller.getAction(actor, map);
            if (action != null)
                return action;
        }
        return null;
    }
}