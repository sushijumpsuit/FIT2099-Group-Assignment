// file: game/ground/Bloodrose.java
package game.grounds;

import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.actors.Actor;
import game.enums.SeedType;

/**
 * `w` : Saps planter on first plant, then hurts neighbours every tick,
 * and also acts as its own Plantable behavior.
 * @author Jia Qian Chow
 */
public class Bloodrose extends Ground implements Plantable {
    private boolean sapDone = false;


    public Bloodrose() {
        super('w', "Bloodrose");
        addCapability(getSeedType());
    }

    @Override
    public SeedType getSeedType() {
        return SeedType.BLOODROSE;
    }

    // First-tick sap + per-tick damage
    @Override
    public void tick(Location loc) {
        super.tick(loc);
        for (Exit exit : loc.getExits()) {
            Actor a = exit.getDestination().getActor();
            if (a != null) {
                a.hurt(10);

                if (!a.isConscious()){
                    a.unconscious(loc.map());
                }
            }
        }
    }

    @Override public int plantCost()         { return 75; }
    @Override public Ground plantResult()    { return this; }

    @Override
    public void afterPlant(Actor actor, Ground planted, GameMap map) {
        if (!sapDone) {
            actor.hurt(5);
            sapDone = true;
        }
    }
}

