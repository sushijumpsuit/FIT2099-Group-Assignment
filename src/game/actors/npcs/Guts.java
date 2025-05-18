package game.actors.npcs;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.enums.Ability;
import game.enums.Comparison;
import game.actions.ListenAction;
import game.behaviours.AttackBehaviour;
import game.behaviours.WanderBehaviour;
import game.conditions.AlwaysCondition;
import game.conditions.AttributeCondition;
import game.conditions.Condition;
import game.actors.npcs.monologues.MonologueHandler;
import game.actors.npcs.monologues.MonologueProvider;
import game.weapons.BareFist;

public class Guts extends Actor {
    private final NPCController controller =
            new StandardNPCController(

            );

    private final MonologueProvider monologueController = new MonologueHandler();

    public Guts() {
        super("Guts", 'g', 500);

        Condition<Actor> hpBelow50 = new AttributeCondition<>(
                BaseActorAttributes.HEALTH, Comparison.LESS_THAN, 50
        );

        monologueController.addMonologueBranch(hpBelow50,
                "WEAK! TOO WEAK TO FIGHT ME!");

        monologueController.addMonologueBranch(new AlwaysCondition(),
                "RAAAAGH!", "I’LL CRUSH YOU ALL!");

        Condition<Actor> hpAbove50 = new AttributeCondition<>(
                BaseActorAttributes.HEALTH, Comparison.GREATER_THAN, 50
        );

        controller.addController( 555, new AttackBehaviour(hpAbove50));
        controller.addController(999, new WanderBehaviour());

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

    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new BareFist();
    }
}
