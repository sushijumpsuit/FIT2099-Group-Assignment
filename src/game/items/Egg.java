package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import game.enums.Ability;
import game.actions.EatAction;
import game.interfaces.EatRule;
import game.interfaces.Edible;
import game.interfaces.HatchRule;


import java.util.ArrayList;
import java.util.List;

/**
 * Represents an egg that can be laid by certain creatures and eaten by actors.
 * Maintains a list of HatchRule and EatRule. When on ground, checks hatchRules each tick;
 * when eaten, checks eatRules.
 */
public class Egg extends Item implements Edible {
    private final List<HatchRule> hatchRules = new ArrayList<>();
    private final List<EatRule>   eatRules   = new ArrayList<>();

    public Egg(String name) {
        super(name, '0', true);
    }

    /** Register one new HatchRule. */
    public void addHatchRule(HatchRule rule) {
        hatchRules.add(rule);
    }

    /** Register one new EatRule. */
    public void addEatRule(EatRule rule) {
        eatRules.add(rule);
    }

    @Override
    public void tick(Location loc) {
        for (HatchRule rule : hatchRules) {
            if (rule.shouldHatch(loc, loc.map())) {
                rule.onHatch(loc, loc.map());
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
    public String eaten(Actor eater, GameMap map) {
        for (EatRule rule : eatRules) {
            if (rule.shouldApply(eater, map)) {
                rule.onEat(eater, map);
                break;
            }
        }
        eater.removeItemFromInventory(this);
        return eater + " eats the " + this;
    }

    /**
     * Helper to place a newly hatched creature in the same tile (if free),
     * otherwise in any adjacent free tile (first‐found).
     */
    public void spawnBaby(Location loc, Actor baby) {
        if (!loc.containsAnActor() && loc.canActorEnter(baby)) {
            loc.addActor(baby);
            return;
        }
        for (Exit e : loc.getExits()) {
            Location dest = e.getDestination();
            if (!dest.containsAnActor() && dest.canActorEnter(baby)) {
                dest.addActor(baby);
                return;
            }
        }
    }
}
