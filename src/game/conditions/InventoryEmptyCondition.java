package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;

/** True if actor’s inventory is empty */
public class InventoryEmptyCondition implements Condition {
    @Override
    public boolean appliesTo(Actor actor, Location loc, GameMap map) {
        if (actor == null) return false;
        return actor.getItemInventory().isEmpty();
    }
}
