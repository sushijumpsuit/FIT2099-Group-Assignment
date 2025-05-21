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
public class SpiritGoat extends Actor implements Curable, Reproduce {
    /** Controller that manages behaviors */
    private final NPCController controller = new StandardNPCController();

    /** Timer counting down until the goat disappears due to rot */
    private int rotTimer = 10;

    /** Counter to track total goats created for unique naming */
    private static int goatCounter = 0;

    /**
     * Constructor for SpiritGoat.
     * Sets up wandering behavior and reproduction behavior triggered by blessed entities.
     */
    public SpiritGoat() {
        super(("Spirit Goat " + ++goatCounter) , 'y', 50);
        addCapability(Status.CURABLE);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(999, wb);
        controller.addController(500, new ReproduceBehaviour(
                this,
                new AdjacentCapabilityCondition<>(Status.BLESSED_BY_GRACE)));
    }


    /**
     * Determines the goat's action for the current turn.
     * Decrements rot timer and removes the goat if timer reaches zero.
     *
     * @param actions List of possible actions
     * @param last The last action performed
     * @param map The game map
     * @param display The display
     * @return The action to be performed this turn
     */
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
        return new SpiritGoat();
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
