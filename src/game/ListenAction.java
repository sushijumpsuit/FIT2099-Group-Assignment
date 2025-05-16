// file: game/gameactions/ListenAction.java
package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;


/** Let the Farmer listen to a nearby NPC. */
public class ListenAction extends Action {
    private final AbstractListenerNPC npc;
    public ListenAction(AbstractListenerNPC npc) {
        this.npc = npc;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        String line = npc.getMonologue(actor, map);
        // We know npc is also an Actor, so we can cast:
        return actor + " listens to " + (npc) + " says: \"" + line + "\"";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + (npc);
    }
}
