package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;

public class Sellen extends Actor {
    private final NPCController controller =
            new StandardNPCController();

    private final MonologueProvider monologueController = new MonologueHandler();

    public Sellen() {
        super("Sellen", 's', 150);
        monologueController.addMonologueBranch(
                new AlwaysCondition(),
                "The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.",
                "You sense it too, don’t you? The Glintstone hums, even now."
        );
        controller.addController(0,new WanderBehaviour());

        addCapability(Ability.TALKABLE);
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
