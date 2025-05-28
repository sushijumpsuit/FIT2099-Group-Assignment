package game.actors.npcs;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.actions.AttackAction;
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
import game.enums.Status;
import game.weapons.BareFist;

/**
 * The class is an NPC that wanders unless its health is above a threshold,
 *  * in which case it will attack neighbors, and offers monologues when
 *  * spoken to by a farmer.
 *  *
 *  * Guts attacks any actor with HP > 50 using bare fists (25 damage,
 *  * 50% hit chance), and alternates between two monologues or a taunt
 *  * when the farmer’s health falls below 50.
 *
 *  Created by : OH QI HEN
 */
public class Guts extends Actor {
    private final NPCController controller =
            new StandardNPCController(

            );

    private final MonologueProvider monologueController = new MonologueHandler();

    /**
     * Constructs a new Guts NPC with 500 HP, attack and wander behaviours,
     * and registers monologue branches for HP‐based taunts.
     */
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

    /**
     * Decides this turn’s action by delegating to the NPCController.
     *
     * @param actions    unused
     * @param last the previous action taken
     * @param map        the current game map
     * @param display    the display to which to print UI
     * @return the next {@link Action}, either attack, wander, or DoNothing
     */
    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Action next = controller.getAction(this, map);
        return next != null ? next : new DoNothingAction();
    }

    /**
     * Offers a {@link ListenAction} when the other actor is adjacent,
     * has the LISTENER ability, and this NPC is TALKABLE.
     *
     * @param other the actor potentially listening
     * @param dir   direction of this NPC from the other
     * @param map   current game map
     * @return an ActionList containing ListenAction if applicable
     */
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

        // 3) If they’re hostile, offer attack:
        if (other.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            list.add(new AttackAction(this, dir));
        }

        return list;
    }


    /**
     * Returns Guts’s intrinsic weapon (bare fists).
     *
     * @return a new  BareFist
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new BareFist();
    }
}
