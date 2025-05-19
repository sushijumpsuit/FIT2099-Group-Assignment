// file: game/condition/InventoryEmptyCondition.java
package game.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/** True when actor’s inventory is empty. */
public class InventoryEmptyCondition implements Condition<Actor> {
    @Override public boolean test(Actor actor, GameMap map) {
        return actor.getItemInventory().isEmpty();
    }
}
