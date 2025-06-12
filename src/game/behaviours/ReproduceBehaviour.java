package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Reproduce;
import game.actions.ReproduceAction;
import game.conditions.Condition;

/**
 * Behavior that determines when a creature should reproduce.
 * Checks a condition and creates a ReproduceAction when appropriate.
 *
 * @author Jia Qian Chow
 */
public class ReproduceBehaviour implements Behaviour {
    private final Condition condition;

    private final Reproduce fertileCreature;

    /**
     * Constructor.
     *
     * @param fertileCreature The creature capable of reproduction
     * @param condition The condition that determines when reproduction occurs
     */
    public ReproduceBehaviour (Reproduce fertileCreature, Condition condition) {
        this.fertileCreature = fertileCreature;
        this.condition = condition;
    }

    /**
     * Returns a ReproduceAction if the condition is met, otherwise null.
     *
     * @param actor The actor performing this behavior
     * @param map The game map
     * @return A ReproduceAction if the condition is satisfied, null otherwise
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);

        if (condition.appliesTo(actor,location, map)) {
            return new ReproduceAction(fertileCreature);
        }
        return null;
    }
}
