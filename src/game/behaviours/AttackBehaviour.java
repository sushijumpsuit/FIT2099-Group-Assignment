// file: game/ConditionalAttackBehaviour.java
package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.*;
import game.actions.AttackAction;
import game.conditions.Condition;

import java.util.*;

/**
 * AttackBehaviour class that causes the other surrounding actor to get attacked by the actor
 * @author OH QI HEN
 */
public class AttackBehaviour implements Behaviour {

    private final List<Condition> conditions;

    /**
     * @param conditions one or more predicates that must *all* pass
     * @throws IllegalArgumentException if no conditions are provided
     */
    public AttackBehaviour(Condition... conditions) {
        if (conditions.length == 0) {
            throw new IllegalArgumentException("Need at least one Condition");
        }
        this.conditions = new ArrayList<>(Arrays.asList(conditions));
    }

    /**
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return an AttackAction() against the first valid target found,
     *    *     or null if no valid target exists
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        for (Exit exit : here.getExits()) {
            Actor target = exit.getDestination().getActor();
            if (target != null && matchesAll(target, map)) {
                return new AttackAction(target, exit.getName());
            }
        }
        return null;
    }


    /**
     *
     * @param target
     * @param map
     * @return true if every condition returns true otherwise  false
     */
    private boolean matchesAll(Actor target, GameMap map) {
        for (Condition cond : conditions) {
            if (!cond.appliesTo(target, map.locationOf(target),map)) {
                return false;
            }
        }
        return true;
    }
}
