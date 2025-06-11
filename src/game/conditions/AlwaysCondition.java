package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;


public class AlwaysCondition implements Condition {
    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        return true;
    }
}
