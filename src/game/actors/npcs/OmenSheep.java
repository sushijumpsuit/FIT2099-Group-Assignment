package game.actors.npcs;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;
import game.actions.AttackAction;
import game.actions.CureAction;
import game.actors.LayEgg;
import game.behaviours.LayEggBehaviour;
import game.behaviours.WanderBehaviour;
import game.conditions.AlwaysCondition;
import game.conditions.ConditionEffectTrigger;
import game.conditions.TurnBasedCondition;
import game.enums.Status;
import game.grounds.Inheritree;
import game.interfaces.Curable;
import game.interfaces.Effect;
import game.items.Egg;

/**
 * Represents an Omen Sheep, a creature that can lay eggs and be cured of rot.
 * Omen Sheep have a limited lifetime (rot timer) and lay eggs every 7 turns.
 * When cured, they create Inheritrees in surrounding locations.
 *
 * modified_by: Jia Qian Chow
 */
public class OmenSheep extends Actor implements Curable, LayEgg {
    /** Controller that manages behaviors */
    private final NPCController controller = new StandardNPCController();

    /** Timer counting down until the sheep disappears due to rot */
    private int rotTimer = 15;

    /** Counter to track total sheep created for unique naming */
    private static int sheepCounter = 0;

    /**
     * Constructor for OmenSheep.
     * Sets up wandering behavior and egg-laying behavior with 7-turn interval.
     */
    public OmenSheep() {
        super(("Omen Sheep " + ++sheepCounter), 'm', 75);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(999, wb);
        controller.addController(500, new LayEggBehaviour(this, new TurnBasedCondition<>(7, true)));
        addCapability(Status.CURABLE);
    }


    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        if (--rotTimer <= 0) {
            map.removeActor(this);
            return new DoNothingAction();
        }
        Action a = controller.getAction(this, map);
        return (a != null) ? a : new DoNothingAction();
    }

    /**
     * Cures the sheep of rot by replacing surrounding locations with Inheritrees.
     *
     * @param farmer The actor performing the cure
     * @param map The game map
     * @param direction The direction of the cure action
     * @return A message describing the cure effect
     */
    @Override
    public String cure(Actor farmer, GameMap map, String direction) {
        Location here = map.locationOf(this);
        for (Exit e : here.getExits()) {
            e.getDestination().setGround(new Inheritree());
        }
        return "Omen Sheep’s rot replaced with Inheritrees!";
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);

        if (other.hasCapability(Status.TALISMAN)) {
            list.add(new CureAction(this, dir));
        }

        // 3) If they’re hostile, offer attack:
        if (other.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            list.add(new AttackAction(this, dir));
        }
        return list;
    }

    /**
     * Creates a new egg that will hatch into an Omen Sheep after 3 turns.
     * The egg provides +10 maximum health when eaten.
     *
     * @return A new Omen Sheep Egg
     */
    @Override
    public Egg layEgg() {

        Egg egg = new Egg("Omen Sheep Egg");
        int healthBoost = 10;

        // 1) hatch after 3 turns on the ground
        egg.addHatchRule(new ConditionEffectTrigger<>(
                new TurnBasedCondition<>(3, false),
                new Effect<>() {
                    @Override
                    public void apply(Location loc) {
                        egg.spawnBaby(loc, new OmenSheep());
                    }
                }
        ));

        // 2) eaten from inventory: +10 max HP
        egg.addEatRule(new ConditionEffectTrigger<>(
                new AlwaysCondition(),
                new Effect<>() {
                    @Override
                    public void apply(Actor eater) {
                        eater.modifyAttributeMaximum(
                                BaseActorAttributes.HEALTH,
                                ActorAttributeOperations.INCREASE,
                                healthBoost
                        );
                    }
                }
        ));

        return egg;
    }

    /**
     * Returns a string representation of the sheep including its remaining lifetime.
     *
     * @return A string describing the sheep
     */
    @Override
    public String toString() {
        return super.toString() + " with " + rotTimer + " lives left ";
    }
}
