package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Reproduce;
import game.actions.ReproduceAction;
import game.conditions.Condition;

public class ReproduceBehaviour implements Behaviour {
    private final Condition condition;

    private final Reproduce fertileCreature;

    public ReproduceBehaviour (Reproduce fertileCreature, Condition condition) {
        this.fertileCreature = fertileCreature;
        this.condition = condition;
    }
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);

        if (condition.test(location, map)) {
            return new ReproduceAction(fertileCreature);
        }
        return null;
    }
}
