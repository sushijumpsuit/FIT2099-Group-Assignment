// file: game/Egg.java
package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import game.enums.Ability;
import game.interfaces.Edible;
import game.interfaces.Trigger;
import game.actions.EatAction;


import java.util.ArrayList;
import java.util.List;

/**
 * Egg class represents an item that can be laid by LayEgg creatures and consumed by actors.
 * Implements the Edible interface to allow actors to eat it for various effects.
 * Uses a trigger-based system to determine hatching conditions and consumption effects.
 *
 * @author Jia Qian Chow
 */
public class Egg extends Item implements Edible {

    /** List of triggers that determine when and how the egg hatches */
    private final List<Trigger<Location>> hatchTriggers = new ArrayList<>();

    /** List of triggers that determine effects when the egg is eaten */
    private final List<Trigger<Actor>>    eatTriggers   = new ArrayList<>();

    /**
     * Constructor to create a new egg with a specific name.
     *
     * @param name The name of the egg (e.g., "Omen Sheep Egg")
     */
    public Egg(String name) {
        super(name, '0', true);
    }

    /**
     * Adds a rule determining when and how this egg hatches.
     * Each rule consists of a condition and an effect that executes when the condition is met.
     *
     * @param t The trigger containing the hatching condition and resulting effect
     */
    public void addHatchRule(Trigger<Location> t) {
        hatchTriggers.add(t);
    }

    /**
     * Adds a rule determining the effects of eating this egg.
     * Each rule consists of a condition and an effect that executes when the condition is met.
     *
     * @param t The trigger containing the consumption condition and resulting effect
     */
    public void addEatRule(Trigger<Actor> t) {
        eatTriggers.add(t);
    }

    /**
     * Called once per turn when the egg is on the ground.
     * Checks all hatching triggers and executes the first one whose condition is met.
     *
     * @param loc The location where the egg currently is
     */
    @Override
    public void tick(Location loc) {
        for (Trigger<Location> t : hatchTriggers) {
            if (t.test(loc, loc.map())) {
                t.fire(loc);
                loc.removeItem(this);
                return;
            }
        }
    }

    /**
     * Returns actions that can be performed on this egg.
     * If the actor can eat, adds an EatAction to the list.
     *
     * @param actor The actor who might perform an action on the egg
     * @param map The current game map
     * @return A list of allowed actions for this egg
     */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList list = new ActionList();
        if (actor.hasCapability(Ability.CAN_EAT)) {
            list.add(new EatAction(this));
        }
        return list;
    }

    /**
     * Executed when an actor eats this egg.
     * Checks all eating triggers and executes the first one whose condition is met.
     *
     * @param eater The actor eating the egg
     * @return A message describing the consumption
     */
    @Override
    public String eaten(Actor eater, GameMap map) {
        for (Trigger<Actor> t : eatTriggers) {
            if (t.test(eater, null)) {
                t.fire(eater);
                break;
            }
        }
        eater.removeItemFromInventory(this);
        return eater + " eats the " + this;
    }

    /**
     * Helper method to place a newly hatched creature in a suitable location.
     * Attempts to place the baby at the egg's location first, then adjacent locations,
     * and finally at the egg's location even if occupied (if possible).
     *
     * @param loc The location where the egg is
     * @param baby The actor to spawn from the hatched egg
     */
    public void spawnBaby(Location loc, Actor baby) {
        if (!loc.containsAnActor() && loc.canActorEnter(baby)) {
            loc.addActor(baby); return;
        }
        for (Exit e : loc.getExits()) {
            Location d = e.getDestination();
            if (!d.containsAnActor() && d.canActorEnter(baby)) {
                d.addActor(baby); return;
            }
        }
        if (loc.canActorEnter(baby)) {
            loc.addActor(baby);
        }
    }
}
