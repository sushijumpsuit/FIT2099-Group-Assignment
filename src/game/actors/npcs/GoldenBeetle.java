package game.actors.npcs;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.actions.AttackAction;
import game.actions.EatAction;
import game.actions.LayEggAction;
import game.actors.LayEgg;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;
import game.enums.Ability;
import game.enums.Status;
import game.interfaces.Edible;
import game.interfaces.Effect;
import game.conditions.AdjacentCapabilityCondition;
import game.conditions.AlwaysCondition;
import game.conditions.ConditionEffectTrigger;
import game.items.Egg;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;

/**
 * This is the main character of REQ 2 which is the Golden Beetle class that represents The Golden Beetle
 *
 * author Lim Teck Hong
 */
public class GoldenBeetle extends Actor implements LayEgg, Edible {

    private static final char   SYMBOL           = 'b';
    private static final int    MAX_HP           = 25;
    private static final int    EGG_FREQUENCY    = 5;
    private static final int    STAMINA_RESTORE  = 20;
    private static final int    RUNES_GRANT      = 1000;
    private static final int    PRIORITY_FOLLOW  = 0;
    private static final int    PRIORITY_WANDER  = 100;

    private final NPCController controller = new StandardNPCController();
    private int eggTimer = EGG_FREQUENCY;

    public GoldenBeetle() {
        super("Golden Beetle", SYMBOL, MAX_HP);

        addCapability(Ability.FOLLOWABLE);
        controller
                .addController(PRIORITY_FOLLOW, new FollowBehaviour())
                .addController(PRIORITY_WANDER, new WanderBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        // 1) If it's time, lay an egg and spend the turn doing nothing:
        if (--eggTimer <= 0) {
            eggTimer = EGG_FREQUENCY;
            return new LayEggAction(this);
        }
        // 2) Otherwise, delegate to your NPCController:
        Action next = controller.getAction(this, map);
        return (next != null) ? next : new DoNothingAction();
    }

    @Override
    public Egg layEgg() {
        Egg egg = new Egg("Golden Beetle Egg");

        egg.addHatchRule(new ConditionEffectTrigger<>(
                new AdjacentCapabilityCondition<>(Status.CURSED),
                new Effect<Location>() {
                    @Override public void apply(Location loc) {
                        Display display = new Display();
                        egg.spawnBaby(loc, new GoldenBeetle());
                        display.println("An egg of golden beetle has hatched");
                    }
                }
        ));

        egg.addEatRule(new ConditionEffectTrigger<>(
                new AlwaysCondition(),
                new Effect<Actor>() {
                    @Override public void apply(Actor eater) {
                        eater.modifyAttribute(
                                BaseActorAttributes.STAMINA,
                                ActorAttributeOperations.INCREASE,
                                STAMINA_RESTORE
                        );
                        eater.addBalance(RUNES_GRANT);
                    }
                }
        ));

        return egg;
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);
        if (other.hasCapability(Ability.CAN_EAT) && dir != null) {
            list.add(new EatAction(this));
        }

        // 3) If they’re hostile, offer attack:
        if (other.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            list.add(new AttackAction(this, dir));
        }

        return list;
    }

    @Override
    public String eaten(Actor eater, GameMap map) {
        // 1) remove _this_ actor from the map
        map.removeActor(this);
        // 2) apply your effects
        eater.heal(15);
        eater.addBalance(1000);
        return String.format("%s eats %s for 15 HP and 1000 runes", eater, this);
    }

    @Override
    public String toString() {
        return super.toString() + " ";
    }

}
