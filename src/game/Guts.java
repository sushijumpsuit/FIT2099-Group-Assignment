// file: game/npc/Guts.java
package game;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;

public class Guts extends AbstractListenerNPC {
    private final NPCController controller =
            new StandardNPCController(

            );

    public Guts() {
        super("Guts", 'g', 500);
        addCapability(Status.HOSTILE_TO_ENEMY);

        addMonologueBranch(new HealthBelowCondition(50),
                "WEAK! TOO WEAK TO FIGHT ME!");

        addMonologueBranch(new AlwaysCondition(),
                "RAAAAGH!", "I’LL CRUSH YOU ALL!");

        controller.addController( 0, new AttackBehaviour(new HealthAboveCondition(50)));
        controller.addController(1, new WanderBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Action next = controller.getAction(this, map);
        return next != null ? next : new DoNothingAction();
    }
}
