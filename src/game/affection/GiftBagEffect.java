package game.affection;

import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;


import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Gives the player a bounded gift bag.
 * Every 10 turns, if more than half full, it automatically drops the oldest gift.
 */
public class GiftBagEffect extends StatusEffect {
    // static lookup so others can fetch the bag by actor
    private static final Map<Actor, GiftBagEffect> lookupTable = new ConcurrentHashMap<>();

    private final GiftBagInterface bag;
    private int tickCounter = 0;

    public GiftBagEffect(Actor owner, int capacity) {
        super("GiftBagEffect");
        this.bag   = new BoundedGiftBag(capacity);
        lookupTable.put(owner, this);
    }


    public static GiftBagEffect get(Actor actor) {
        return lookupTable.get(actor);
    }

    /** Offer a gift to the bag. Returns true if accepted. */
    public boolean giveGift(Gift gift) {
        return bag.store(gift);
    }



    /** Number of gifts currently stored. */
    public int bagSize() {
        return bag.size();
    }

    @Override
    public void tick(Location location, Actor actor) {
        if (++tickCounter % 10 == 0 && bag.size() > bag.capacity() / 2) {
            bag.retrieve();
        }
    }

    public boolean removeGift(Gift gift) {
        return bag.remove(gift);
    }

    public Collection<Gift> peekAll() {
        return bag.peekAll();
    }
}
