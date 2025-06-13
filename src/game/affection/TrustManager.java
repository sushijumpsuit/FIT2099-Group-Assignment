// game/affection/TrustManager.java
package game.affection;

import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.Actor;
import game.affection.gifts.Gift;

public interface TrustManager {
    int  getTrust();
    void tick(Location where, Actor self);

    void recordGift(Gift gift);
}
