package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.LayEgg;
import game.actions.LayEggAction;
import game.conditions.Condition;

/**
 * Behavior that determines when a creature should lay an egg.
 * Checks a condition and creates a LayEggAction when appropriate.
 *
 * @author Jia Qian Chow
 */
public class LayEggBehaviour implements Behaviour {
    private final Condition condition;
    private final LayEgg layEggCreature;

    /**
     * Constructor.
     *
     * @param layEggCreature The creature that will lay the egg
     * @param condition The condition that determines when to lay an egg
     */
    public LayEggBehaviour (LayEgg layEggCreature, Condition condition) {
        this.layEggCreature = layEggCreature;
        this.condition = condition;
    }

    /**
     * Returns a LayEggAction if the condition is met, otherwise null.
     *
     * @param actor The actor performing this behavior
     * @param map The game map
     * @return A LayEggAction if the condition is satisfied, null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);

        if (condition.appliesTo(actor,location, map)) {
            return new LayEggAction(layEggCreature);
        }
        return null;
    }
}
