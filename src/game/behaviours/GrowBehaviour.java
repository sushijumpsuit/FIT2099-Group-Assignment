package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actions.GrowAction;
import game.conditions.Condition;
import game.interfaces.Growing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GrowBehaviour implements Behaviour {

    private final Growing growingActor;
    private final List<Condition> conditions;

    public GrowBehaviour (Growing actor, Condition... conditions) {
        this.growingActor = actor;
        if (conditions.length == 0) {
            throw new IllegalArgumentException("Need at least one Condition");
        }
        this.conditions = new ArrayList<>(Arrays.asList(conditions));
    }
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        if (matchesAll(actor, map)) {
            return new GrowAction(growingActor, "");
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
