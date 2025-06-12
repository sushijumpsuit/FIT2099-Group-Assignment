package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

public class SurroundingContainsActorCondition implements Condition{
    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        List<Exit> surrounding = loc.getExits();
        for (Exit e: surrounding) {
            if (e.getDestination().containsAnActor()) {
                return true;
            }
        }
        return false;
    }
}
