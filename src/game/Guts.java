// file: game/npc/Guts.java
package game;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;

public class Guts extends Actor {
    private final NPCController controller =
            new StandardNPCController(

            );

    private final MonologueProvider monologueController = new MonologueHandler();

    public Guts() {
        super("Guts", 'g', 500);
        addCapability(Status.HOSTILE_TO_ENEMY);

        monologueController.addMonologueBranch(new HealthBelowCondition(50),
                "WEAK! TOO WEAK TO FIGHT ME!");

        monologueController.addMonologueBranch(new AlwaysCondition(),
                "RAAAAGH!", "I’LL CRUSH YOU ALL!");

        controller.addController( 0, new AttackBehaviour(new HealthAboveCondition(50)));
        controller.addController(1, new WanderBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Action next = controller.getAction(this, map);
        return next != null ? next : new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);
        boolean adjacent = map.locationOf(other).getExits().stream()
                .anyMatch(e -> e.getDestination().getActor() == this);
        if (adjacent
                && other.hasCapability(Ability.LISTENER)
                && this.hasCapability(Ability.TALKABLE)) {
            list.add(new ListenAction(this,monologueController));
        }
        return list;
    }
}
