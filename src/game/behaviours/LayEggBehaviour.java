package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.LayEgg;
import game.actions.LayEggAction;
import game.conditions.Condition;

public class LayEggBehaviour implements Behaviour {
    private final Condition condition;
    private final LayEgg layEggCreature;

    public LayEggBehaviour (LayEgg layEggCreature, Condition condition) {
        this.layEggCreature = layEggCreature;
        this.condition = condition;
    }
    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);

        if (condition.test(location, map)) {
            return new LayEggAction(layEggCreature);
        }
        return null;
    }
}
