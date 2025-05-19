// file: game/gameactions/CureAction.java
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.*;
import game.interfaces.Curable;


/** Generic 1→1 CureAction→Curable */
public class CureAction extends Action {
    private final Curable target;
    private final String  direction;
    private static final int COST = 50;

    public CureAction(Curable target, String direction) {
        this.target    = target;
        this.direction = direction;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        Integer stam = actor.getAttribute(BaseActorAttributes.STAMINA);
        if (stam == null || stam < COST) {
            return "Not enough stamina to use the Talisman.";
        }
        actor.modifyAttribute(
                BaseActorAttributes.STAMINA,
                ActorAttributeOperations.DECREASE,
                COST
        );

        return target.cure(actor, map, direction);

    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " uses the Talisman on " + direction;
    }
}
