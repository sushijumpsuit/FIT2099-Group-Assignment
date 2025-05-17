// file: game/npc/Sellen.java
package game;

import game.*;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;

public class Sellen extends AbstractListenerNPC {
    private final StandardNPCController controller =
            new StandardNPCController();

    public Sellen() {
        super("Sellen", 's', 150);
        addMonologueBranch(
                new AlwaysCondition(),
                "The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.",
                "You sense it too, don’t you? The Glintstone hums, even now."
        );
        controller.addController(0,new WanderBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Action next = controller.getAction(this, map);
        return next != null ? next : new DoNothingAction();
    }
}
