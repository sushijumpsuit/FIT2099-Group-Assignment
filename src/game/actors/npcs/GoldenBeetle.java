package game.actors.npcs;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.actions.AttackAction;
import game.actions.EatAction;
import game.actions.LayEggAction;
import game.actors.LayEgg;
import game.behaviours.FollowBehaviour;
import game.behaviours.LayEggBehaviour;
import game.behaviours.WanderBehaviour;
import game.conditions.TurnBasedCondition;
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
public class GoldenBeetle extends SentientCreature implements LayEgg, Edible {

    private static final char   SYMBOL           = 'b';
    private static final int    MAX_HP           = 25;
    private static final int    EGG_FREQUENCY    = 5;
    private static final int    STAMINA_RESTORE  = 20;
    private static final int    RUNES_GRANT      = 1000;
    private static final int    PRIORITY_FOLLOW  = 0;
    private static final int    PRIORITY_WANDER  = 100;
    private static int beetleCount = 0;
    private final NPCController controller = new StandardNPCController();
    private int eggTimer = EGG_FREQUENCY;

    public GoldenBeetle(CreaturePersonality creaturePersonality) {
        super("Golden Beetle", SYMBOL, MAX_HP,creaturePersonality);

        addCapability(Ability.FOLLOWABLE);
        // Golden Beetle instincts
        addInstinct(new FollowBehaviour());
        addInstinct(new WanderBehaviour());
        addInstinct(new LayEggBehaviour(this, new TurnBasedCondition<>(5, true)));
    }


    /**
     * Template method for subclasses to handle their lifecycle.
     *
     * @param map The game map
     * @return true if the creature should continue living
     */
    @Override
    protected boolean isAlive(GameMap map) {
        // Handle egg laying timing
        if (--eggTimer <= 0) {
            eggTimer = EGG_FREQUENCY;
            // Lay egg logic would go here
        }
        return true; // Golden beetles don't die from age
    }

    public static GoldenBeetle bornMethodical() {
        return new GoldenBeetle(new MethodicalPersonality());
    }

    public static GoldenBeetle bornImpulsive() {
        return new GoldenBeetle(new ImpulsivePersonality());
    }

    public static GoldenBeetle bornAdaptive() {
        return new GoldenBeetle(new AdaptivePersonality());
    }

    @Override
    public Egg layEgg() {
        Egg egg = new Egg("Golden Beetle Egg");

        egg.addHatchRule(new ConditionEffectTrigger<>(
                new AdjacentCapabilityCondition<>(Status.CURSED),
                new Effect<Location>() {
                    @Override public void apply(Location loc) {

                        GoldenBeetle baby;
                        double random = Math.random();
                        if (random < 0.6) {
                            baby = GoldenBeetle.bornMethodical();  // 60% methodical
                        } else if (random < 0.9) {
                            baby = GoldenBeetle.bornImpulsive();   // 30% impulsive
                        } else {
                            baby = GoldenBeetle.bornAdaptive();    // 10% adaptive
                        }

                        egg.spawnBaby(loc, baby);
                        Display display = new Display();
                        display.println("A " + baby.toString() + " has hatched from an egg!");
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
