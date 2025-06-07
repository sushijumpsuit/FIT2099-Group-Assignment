package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actors.npcs.GoldenBeetle;

/** Spawns a GoldenBeetle adjacent to the buyer. */
public class SpawnGoldenBeetleEffect implements PurchaseEffect {
    @Override
    public void apply(Actor buyer, GameMap map) {
        GoldenBeetle beetle =  GoldenBeetle.bornMethodical();
        Location buyerLoc = map.locationOf(buyer);

        for (Exit e : buyerLoc.getExits()) {
            Location dest = e.getDestination();
            if (dest.canActorEnter(beetle) && !dest.containsAnActor()) {
                dest.addActor(beetle);
                return;
            }
        }
        // If nowhere adjacent, try buyer’s tile
        if (buyerLoc.canActorEnter(beetle)) {
            buyerLoc.addActor(beetle);
        }
    }
}
