package game.actors.npcs;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;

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
import game.items.Egg;
import game.items.GoldenBeetleEggRule;

/**
 * Golden Beetle:
 *  • 25 HP (symbol='b'). Immune to rot (no rotTimer).
 *  • Every 5 turns, lay a “Golden Beetle Egg” via LayEggBehaviour. Those eggs hatch only if adjacent to CURSED.
 *  • Can wander but will follow the first FOLLOWABLE actor it sees (priority 0=follow, 100=wander),
 *    except when it’s time to lay egg (laying takes priority).
 *  • If Farmer is adjacent: Farmer can EatAction on beetle on the ground
 *    → heal 15 HP and +1000 runes; beetle is removed immediately.
 *  • layEgg() returns an Egg with GoldenBeetleEggRule (hatch+eat rule).
 *  • If the Beetle Egg is in Farmer’s inventory, Farmer can eat to restore 20 stamina.
 */
public class GoldenBeetle extends SentientCreature implements LayEgg, Edible {

    private static final char SYMBOL = 'b';
    private static final int MAX_HP = 25;
    private static final int EGG_FREQUENCY = 5;
    private static final int STAMINA_RESTORE = 20;
    private static final int RUNES_GRANT = 1000;
    private static final int PRIORITY_FOLLOW = 0;
    private static final int PRIORITY_WANDER = 100;

    private final NPCController controller = new StandardNPCController();
    private int eggTimer = EGG_FREQUENCY;

    public GoldenBeetle(CreaturePersonality creaturePersonality) {
        super("Golden Beetle", SYMBOL, MAX_HP,creaturePersonality);

        addCapability(Ability.FOLLOWABLE);
        // Golden Beetle instincts
        addInstinct(new LayEggBehaviour(this, new TurnBasedCondition(5, true)));
        addInstinct(new FollowBehaviour());
        addInstinct(new WanderBehaviour());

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
        GoldenBeetleEggRule rule = new GoldenBeetleEggRule();
        egg.addHatchRule(rule);
        egg.addEatRule(rule);
        return egg;
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);
        // If other can eat and is adjacent, allow EatAction(this) → heals + runs, removes beetle
        boolean adjacent = (dir != null);
        if (adjacent && other.hasCapability(Ability.CAN_EAT)) {
            list.add(new EatAction(this));
        }
        if (other.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            list.add(new AttackAction(this, dir));
        }
        return list;
    }

    @Override
    public String eaten(Actor eater, GameMap map) {
        // 1) Remove beetle from map
        map.removeActor(this);
        // 2) Heal + grant runes
        eater.heal(15);
        eater.addBalance(RUNES_GRANT);
        return String.format("%s eats %s for 15 HP and 1000 runes", eater, this);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
