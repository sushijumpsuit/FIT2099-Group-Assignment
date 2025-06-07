package game.actors.npcs;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;
import game.actions.AttackAction;
import game.actions.CureAction;
import game.actors.Reproduce;
import game.behaviours.ReproduceBehaviour;
import game.behaviours.WanderBehaviour;
import game.conditions.AdjacentCapabilityCondition;
import game.enums.Status;
import game.interfaces.Curable;


/**
 * Represents a Spirit Goat which can reproduce and be cured of rot.
 * Spirit Goats have a limited lifetime (rot timer)
 * reproduce when near entities with BLESSED_BY_GRACE.
 *
 * modified_by:  Jia Qian Chow
 */
public class SpiritGoat extends SentientCreature implements Curable, Reproduce {
    /** Controller that manages behaviors */
    private final NPCController controller = new StandardNPCController();

    /** Timer counting down until the goat disappears due to rot */
    private int rotTimer = 10;

    /** Counter to track total goats created for unique naming */
    private static int goatCounter = 0;

    private int vitality = 10; // how much life force this goat has

    /**
     * Constructor for SpiritGoat.
     * Sets up wandering behavior and reproduction behavior triggered by blessed entities.
     */
    public SpiritGoat(CreaturePersonality personality) {
        super(("Spirit Goat " + ++goatCounter) , 'y', 50,personality);
        addCapability(Status.CURABLE);


        addInstinct(new WanderBehaviour());
        addInstinct(new ReproduceBehaviour(this,  new AdjacentCapabilityCondition<>(Status.BLESSED_BY_GRACE)));

    }

    /**
     * Creates a methodical Spirit Goat (A2 behavior).
     * This goat has a systematic, organized personality.
     */
    public static SpiritGoat bornMethodical() {
        return new SpiritGoat(new MethodicalPersonality());
    }

    /**
     * Creates an impulsive Spirit Goat (REQ1 behavior).
     * This goat has a spontaneous, impulsive personality.
     */
    public static SpiritGoat bornImpulsive() {
        return new SpiritGoat(new ImpulsivePersonality());
    }

    /**
     * Creates an adaptive Spirit Goat.
     * This goat learns and adapts from experience.
     */
    public static SpiritGoat bornAdaptive() {
        return new SpiritGoat(new AdaptivePersonality());
    }





    /**
     * Template method for subclasses to handle their lifecycle.
     *
     * @param map The game map
     * @return true if the creature should continue living
     */
    @Override
    protected boolean isAlive(GameMap map) {
        vitality--;

        if (vitality <= 0) {
            map.removeActor(this);
            return false;
        }

        return true;
    }

    /**
     * Cures the goat of rot by resetting its rot timer.
     *
     * @param farmer The actor performing the cure
     * @param map The game map
     * @param direction The direction of the cure action
     * @return A message describing the cure effect
     */
    @Override
    public String cure(Actor farmer, GameMap map, String direction) {
        rotTimer = 10;
        return "Spirit Goat’s rot has been cleansed!";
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
     * Creates a new Spirit Goat for reproduction.
     *
     * @return A new Spirit Goat instance
     */
    @Override
    public Actor reproduce() {
        // Offspring tend to inherit similar personalities but can vary
        // This shows object thinking - the parent influences the child's nature
        if (Math.random() < 0.7) {
            return SpiritGoat.bornMethodical(); // Most offspring are methodical
        } else {
            return SpiritGoat.bornImpulsive(); // Some are impulsive
        }
    }

    /**
     * Returns a string representation of the goat including its remaining lifetime.
     *
     * @return A string describing the goat
     */
    @Override
    public String toString() {
        return super.toString() + " with " + rotTimer + " lives left ";
    }
}
