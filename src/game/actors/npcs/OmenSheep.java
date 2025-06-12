package game.actors.npcs;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;

import game.actions.AttackAction;
import game.actions.CureAction;

import game.actors.LayEgg;
import game.behaviours.LayEggBehaviour;
import game.behaviours.WanderBehaviour;
import game.conditions.TurnBasedCondition;
import game.enums.Status;
import game.grounds.Inheritree;
import game.interfaces.Curable;
import game.items.Egg;
import game.items.OmenSheepEggRule;

/**
 * Omen Sheep:
 *  • 75 HP, rotTimer=15 → if hits zero on its own turn, it disappears.
 *  • Wanders by default; every 7 turns → LayEggBehaviour(this, 7-tick).
 *  • Cured by TALISMAN: turns adjacent ground into Inheritree & reset rotTimer.
 *  • layEgg() returns an Egg configured with OmenSheepEggRule.
 */
public class OmenSheep extends SentientCreature implements Curable, LayEgg {

    /** Timer counting down until the sheep disappears due to rot */
    private int rotTimer = 15;

    /** Counter to track total sheep created for unique naming */
    private static int sheepCounter = 0;

    /**
     * Constructor for OmenSheep.
     * Sets up wandering behavior and egg-laying behavior with 7-turn interval.
     */
    public OmenSheep(CreaturePersonality personality) {
        super(("Omen Sheep " + ++sheepCounter), 'm', 75, personality);

        // Omen Sheep instincts
        addInstinct(new LayEggBehaviour(this, new TurnBasedCondition(7, true)));
        addInstinct(new WanderBehaviour());

    }

    public static OmenSheep bornMethodical() {
        return new OmenSheep(new MethodicalPersonality());
    }

    public static OmenSheep bornImpulsive() {
        return new OmenSheep(new ImpulsivePersonality());
    }

    public static OmenSheep bornAdaptive() {
        return new OmenSheep(new AdaptivePersonality());
    }


    /**
     * Template method for subclasses to handle their lifecycle.
     *
     * @param map The game map
     * @return true if the creature should continue living
     */
    @Override
    protected boolean isAlive(GameMap map) {
        if (--rotTimer <= 0) {
            map.removeActor(this);
            return false;
        }
        return true;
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
        rotTimer = 15;
        return "Omen Sheep’s rot replaced with Inheritrees!";
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);
        if (other.hasCapability(Status.TALISMAN)) {
            list.add(new CureAction(this, dir));
        }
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
        OmenSheepEggRule rule = new OmenSheepEggRule();
        egg.addHatchRule(rule);
        egg.addEatRule(rule);
        return egg;
    }

    /**
     * Returns a string representation of the sheep including its remaining lifetime.
     *
     * @return A string describing the sheep
     */
    @Override
    public String toString() {
        return super.toString() + " (rotTimer=" + rotTimer + ")";
    }
}
