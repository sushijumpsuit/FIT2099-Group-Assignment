package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actors.npcs.OmenSheep;
import game.actors.npcs.merchants.MerchantType;

/** Finds Sellen on the map and spawns an OmenSheep next to her. */
public class SpawnOmenSheepEffect implements PurchaseEffect {
    @Override
    public void apply(Actor buyer, GameMap map) {
        OmenSheep sheep = OmenSheep.bornMethodical();
        Actor sellen = null;
        Location sellenLoc = null;

        // 1) Find Sellen
        for (int x : map.getXRange()) {
            for (int y : map.getYRange()) {
                Location loc = map.at(x, y);
                Actor a = loc.getActor();
                if (a != null && a.hasCapability(MerchantType.SELLEN)) {
                    sellen = a;
                    sellenLoc = loc;
                    break;
                }
            }
            if (sellenLoc != null) break;
        }

        if (sellenLoc != null) {
            // 2) Place new OmenSheep adjacent
            for (Exit e : sellenLoc.getExits()) {
                Location dest = e.getDestination();
                if (dest.canActorEnter(sheep) && !dest.containsAnActor()) {
                    dest.addActor(sheep);
                    return;
                }
            }
        }
    }
}
