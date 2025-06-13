package game.affection.giftbags;

import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.affection.gifts.Gift;


import java.util.Collection;
import java.util.Map;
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


    /**
     * Constructs a new GiftBagEffect for the given actor with the specified capacity.
     *
     * @param owner    the actor who owns this gift bag
     * @param capacity the maximum number of gifts the bag can store
     */
    public GiftBagEffect(Actor owner, int capacity) {
        super("GiftBagEffect");
        this.bag   = new BoundedGiftBag(capacity);
        lookupTable.put(owner, this);
    }



    /**
     * Retrieves the {@link GiftBagEffect} instance associated with the given actor.
     *
     * @param actor the actor to look up
     * @return the associated GiftBagEffect, or null if none exists
     */
    public static GiftBagEffect get(Actor actor) {
        return lookupTable.get(actor);
    }


    /**
     * Attempts to store a gift in the bag.
     *
     * @param gift the gift to add
     * @return true if added successfully, false if the bag is full
     */
    public boolean giveGift(Gift gift) {
        return bag.store(gift);
    }




    /**
     * @return the current number of gifts in the bag
     */
    public int bagSize() {
        return bag.size();
    }




    /**
     * Called every game tick. Automatically evicts the oldest gift
     * every 10 turns if the bag is more than half full.
     *
     * @param location the location of the actor
     * @param actor    the actor who owns the gift bag
     */
    @Override
    public void tick(Location location, Actor actor) {
        if (++tickCounter % 10 == 0 && bag.size() > bag.capacity() / 2) {
            bag.retrieve();
        }
    }


    /**
     * Removes a specific gift from the bag.
     *
     * @param gift the gift to remove
     * @return true if removed, false otherwise
     */
    public boolean removeGift(Gift gift) {
        return bag.remove(gift);
    }


    /**
     * @return a collection of all currently stored gifts
     */
    public Collection<Gift> peekAll() {
        return bag.peekAll();
    }
}
