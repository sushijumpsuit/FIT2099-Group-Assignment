// file: game/MonologueProvider.java
package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.positions.GameMap;



/**
 * Any Actor that can be listened to implements this and supplies its
 * ordered MonologueCondition list.  The default methods handle
 * selecting a line and offering a ListenAction.
 */
public interface MonologueProvider {

    Actor getSpeaker();

    /** Your NPC returns its static Monologue here. */
    Monologue getMonologueInstance();

    /** Called by ListenAction to pick the actual line. */
    default String getMonologue(Actor listener, GameMap map) {
        return getMonologueInstance().getLine(listener, getSpeaker(), map);
    }

    /**
     * Offer a ListenAction when the other is a LISTENER, this is TALKABLE,
     * and the NPC is adjacent to the other.
     */
    default ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = new ActionList();

        Actor speaker = getSpeaker();
        boolean adjacent = map.locationOf(other)
                .getExits().stream()
                .anyMatch(e -> e.getDestination().getActor() == speaker);

        if (other.hasCapability(Ability.LISTENER)
                && speaker.hasCapability(Ability.TALKABLE)
                && adjacent) {
            list.add(new ListenAction(this));
        }
        return list;
    }
}