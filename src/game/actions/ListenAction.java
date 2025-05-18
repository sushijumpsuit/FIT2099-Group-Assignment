
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.npcs.monologues.MonologueProvider;


public class ListenAction extends Action {
    private final Actor speaker;
    private final MonologueProvider monologue;

    public ListenAction(Actor speaker, MonologueProvider monologue) {
        this.speaker   = speaker;
        this.monologue = monologue;
    }

    @Override
    public String execute(Actor listener, GameMap map) {
        String line = monologue.getMonologue(listener, map);
        return listener + " listens to " + speaker + " saying: \"" + line + "\"";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + speaker;
    }
}
