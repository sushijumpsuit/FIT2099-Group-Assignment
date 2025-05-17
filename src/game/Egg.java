package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public class Egg extends Item implements Edible {
    private final int healthBoost;
    private final int staminaBoost;
    private final LinkedHashMap<Condition, Supplier<Actor>> hatchBranches = new LinkedHashMap<>();

    /***
     * Constructor
     */
    public Egg(String name, int healthBoost,int staminaBoost) {
        super(name, '0', true);
        this.healthBoost = healthBoost;
        this.staminaBoost = staminaBoost;

    }

    /**
     * Register a (possibly dynamic) condition under which this egg will hatch into the supplied Actor.
     * Conditions are tested in insertion order.
     */
    public void addHatchBranch(Condition cond, Supplier<Actor> factory) {
        hatchBranches.put(cond, factory);
    }

    private void spawnBaby(Location loc, Actor baby) {
        // try the egg tile first
        if (!loc.containsAnActor()) {
            loc.addActor(baby);
            return;
        }
        // otherwise first free adjacent
        for (Exit exit : loc.getExits()) {
            Location d = exit.getDestination();
            if (!d.containsAnActor() && d.canActorEnter(baby)) {
                d.addActor(baby);
                return;
            }
        }
        // if all else fails and egg tile is passable, drop it there
        if (loc.canActorEnter(baby)) {
            loc.addActor(baby);
        }
    }

    @Override
    public void tick(Location loc) {
        for (Map.Entry<Condition, Supplier<Actor>> e : hatchBranches.entrySet()) {
            if (e.getKey().test(this, loc.map())) {
                spawnBaby(loc, e.getValue().get());
                loc.removeItem(this);
                return;
            }
        }
    }

    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = new ActionList();
        if (actor.hasCapability(Ability.CAN_EAT)) {
            actions.add(new EatAction(this));
        }
        return actions;
    }

    @Override
    public String eaten(Actor eater) {
        // Increase max health
        eater.modifyAttributeMaximum(
                BaseActorAttributes.HEALTH,
                ActorAttributeOperations.INCREASE,
                healthBoost
        );

        eater.modifyAttribute(
                BaseActorAttributes.STAMINA,
                ActorAttributeOperations.INCREASE,
                staminaBoost
        );

        eater.removeItemFromInventory(this);

        return eater + " eats " + this + " and gains " + healthBoost + " maximum health";
    }
}
