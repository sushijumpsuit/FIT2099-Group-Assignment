package game.conditions;



import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/** Always returns true (use as your “otherwise” branch). */
public class AlwaysCondition implements Condition<Actor> {
    @Override public boolean test(Actor actor, GameMap map) { return true; }
}
