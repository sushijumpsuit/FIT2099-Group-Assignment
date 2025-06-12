package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actors.npcs.GoldenBeetle;
import game.conditions.AdjacentStatusCondition;
import game.conditions.TurnBasedCondition;
import game.enums.Status;
import game.interfaces.EatRule;
import game.interfaces.HatchRule;

import java.util.Random;

/**
 * • After 5 turns on the ground (autoReset=true), if adjacent to any CURSED → spawn GoldenBeetle.
 * • When eaten from inventory, restore eater’s stamina +20.
 */
public class GoldenBeetleEggRule implements HatchRule, EatRule {

    private final TurnBasedCondition hatchCond = new TurnBasedCondition(5, true);
    private final AdjacentStatusCondition cursedCheck = new AdjacentStatusCondition(Status.CURSED);
    private static final int STAMINA_RESTORE = 20;

    @Override
    public boolean shouldHatch(Location loc, GameMap map) {
        if (!hatchCond.appliesTo(null, loc, map)) {
            return false;
        }
        return cursedCheck.appliesTo(null, loc, map);
    }

    @Override
    public void onHatch(Location loc, GameMap map) {
        Random random = new Random();
        GoldenBeetle baby;
        if (random.nextBoolean()) {
            baby = GoldenBeetle.bornMethodical();
        } else {
            baby = GoldenBeetle.bornImpulsive();
        }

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

    @Override
    public boolean shouldApply(Actor eater, GameMap map) {
        return true; // always true when eaten from inventory
    }

    @Override
    public void onEat(Actor eater, GameMap map) {
        eater.modifyAttribute(
                edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes.STAMINA,
                edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations.INCREASE,
                STAMINA_RESTORE
        );
    }
}
