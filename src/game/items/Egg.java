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

public class Egg extends Item implements Edible {

    // now mutable lists
    private final List<Trigger<Location>> hatchTriggers = new ArrayList<>();
    private final List<Trigger<Actor>>    eatTriggers   = new ArrayList<>();

    public Egg(String name) {
        super(name, '0', true);
    }

    /**
     * Builder: add one hatch rule
     */
    public void addHatchRule(Trigger<Location> t) {
        hatchTriggers.add(t);
    }

    /**
     * Builder: add one eat rule
     */
    public void addEatRule(Trigger<Actor> t) {
        eatTriggers.add(t);
    }

    @Override
    public void tick(Location loc) {
        for (Trigger<Location> t : hatchTriggers) {
            if (t.test(loc, loc.map())) {
                System.out.println("im at egg hatching condition checking.");
                t.fire(loc);
                loc.removeItem(this);
                return;
            }
        }
    }

    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList list = new ActionList();
        if (actor.hasCapability(Ability.CAN_EAT)) {
            list.add(new EatAction(this));
        }
        return list;
    }

    @Override
    public String eaten(Actor eater) {
        for (Trigger<Actor> t : eatTriggers) {
            if (t.test(eater, null)) {
                t.fire(eater);
                break;
            }
        }
        eater.removeItemFromInventory(this);
        return eater + " eats the " + this;
    }

    /** helper to place the baby */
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
