package game.grounds;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.actors.Actor;
import game.enums.SeedType;
import game.enums.Status;

/**
 * `t` : Heals neighbours each turn, and also acts as the Plantable behavior
 * for its own seed.
 * @author Jia Qian Chow
 */
public class Inheritree extends Ground implements Plantable {
    private boolean convertedBlight = false;

    public Inheritree() {
        super('t', "Inheritree");
        addCapability(getSeedType());
        addCapability(Status.BLESSED_BY_GRACE);
    }

    @Override
    public SeedType getSeedType() {
        return SeedType.INHERITREE;
    }

    // Per-turn healing/stamina restore
    @Override
    public void tick(Location loc) {
        super.tick(loc);
        for (Exit exit : loc.getExits()) {
            Actor a = exit.getDestination().getActor();
            if (a != null && a.isConscious()) {
                a.heal(5);
                Integer s = a.getAttribute(BaseActorAttributes.STAMINA);
                if (s != null) {
                    a.modifyAttribute(BaseActorAttributes.STAMINA,
                            ActorAttributeOperations.INCREASE, 5);
                }
            }
        }
    }

    //
    // --- Plantable interface implementation ---
    //

    // cost to plant an Inheritree
    @Override public int plantCost() { return 25; }

    // plantResult returns a fresh Inheritree tile
    @Override public Ground plantResult() { return this; }

    // once-only blight → soil conversion
    @Override
    public void afterPlant(Actor actor, Ground planted, GameMap map) {
        if (!convertedBlight) {
            Location here = map.locationOf(actor);
            here.getExits().stream()
                    .map(Exit::getDestination)
                    .filter(loc2 -> loc2.getGround().hasCapability(Status.CURABLE))
                    .forEach(loc2 -> loc2.setGround(new Soil()));
            convertedBlight = true;
        }
        // NOTE: seed-removal stays in the default Seed.afterPlant
    }
}

