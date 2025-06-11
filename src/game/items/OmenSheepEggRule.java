package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.npcs.GoldenBeetle;
import game.actors.npcs.OmenSheep;
import game.conditions.AlwaysCondition;
import game.conditions.TurnBasedCondition;
import game.interfaces.EatRule;
import game.interfaces.HatchRule;

import java.util.Random;


/**
 * • Hatches into a new OmenSheep after 3 ground‐ticks.
 * • If eaten from inventory, increases eater’s max health by +10.
 */
public class OmenSheepEggRule implements HatchRule, EatRule {

    private final TurnBasedCondition hatchCond = new TurnBasedCondition(3, false);
    private final AlwaysCondition eatCond    = new AlwaysCondition();
    private static final int HEALTH_BOOST    = 10;

    @Override
    public boolean shouldHatch(Location loc, GameMap map) {
        return hatchCond.appliesTo(null, loc, map);
    }

    @Override
    public void onHatch(Location loc, GameMap map) {
        Random random = new Random();
        OmenSheep baby;
        if (random.nextBoolean()) {
            baby = OmenSheep.bornMethodical();
        } else {
            baby = OmenSheep.bornImpulsive();
        }

        // 1) Try same tile
        if (!loc.containsAnActor() && loc.canActorEnter(baby)) {
            loc.addActor(baby);
            return;
        }
        // 2) Try adjacent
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
        return eatCond.appliesTo(eater, null, map);
    }

    @Override
    public void onEat(Actor eater, GameMap map) {
        eater.modifyAttributeMaximum(
                edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes.HEALTH,
                edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations.INCREASE,
                HEALTH_BOOST
        );
    }
}
