
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.npcs.monologues.MonologueProvider;

/**
 * The class is an action that allows one actor (the listener) to hear a random
 *  * monologue line from another actor (the speaker).
 *  Created by : OH QI HEN
 */

public class ListenAction extends Action {
    private final Actor speaker;
    private final MonologueProvider monologue;



    /**
     * Constructs a new {@code ListenAction}.
     *
     * @param speaker   the actor who will speak (must be TALKABLE)
     * @param monologue the monologue provider containing conditional lines
     */
    public ListenAction(Actor speaker, MonologueProvider monologue) {
        this.speaker   = speaker;
        this.monologue = monologue;
    }



    /**
     * Executes this action: retrieves one line from the speaker’s monologue pool
     * and formats it as:
     * {@code "<listener> listens to <speaker> saying: \"<line>\""}.
     *
     * @param listener the actor performing the listening
     * @param map      the game map (used by some conditions)
     * @return a human-readable description of the listening event
     */
    @Override
    public String execute(Actor listener, GameMap map) {
        String line = monologue.getMonologue(listener, map);
        return listener + " listens to " + speaker + " saying: \"" + line + "\"";
    }


    /**
     * The text to display in a menu when this action is available.
     *
     * @param actor the actor to whom this menu description will be shown
     * @return menu text like "<actor> listens to <speaker>"
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + speaker;
    }
}
