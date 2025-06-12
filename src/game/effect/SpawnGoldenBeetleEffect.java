package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.*;
import game.actors.npcs.GoldenBeetle;

/** Spawns a GoldenBeetle adjacent to the buyer. */
public class SpawnGoldenBeetleEffect implements Effect {
    @Override
    public void apply(Actor actor, GameMap map) {
        GoldenBeetle beetle =  GoldenBeetle.bornMethodical();
        Location buyerLoc = map.locationOf(actor);

        for (Exit e : buyerLoc.getExits()) {
            Location dest = e.getDestination();
            if (dest.canActorEnter(beetle) && !dest.containsAnActor()) {
                dest.addActor(beetle);
                return;
            }
        }
        // If nowhere adjacent, try actor’s tile
        if (buyerLoc.canActorEnter(beetle)) {
            buyerLoc.addActor(beetle);
        }
    }
}
