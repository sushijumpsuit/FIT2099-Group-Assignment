package game.affection.giftbags;

import game.affection.gifts.Gift;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;

/** Bounded FIFO implementation of GiftBagInterface. */
public class BoundedGiftBag implements GiftBagInterface {
    private final int max;
    private final Deque<Gift> queue = new ArrayDeque<>();

    /**
     *Constructs a new BoundedGiftBag with the given maximum capacity.
     * @param maxCapacity the maximum number of gifts this bag can hold
     */
    public BoundedGiftBag(int maxCapacity) {
        this.max = maxCapacity;
    }


    /**
     * Attempts to store a gift in the bag.
     *
     * @param gift the {@link Gift} to store
     * @return true if the gift was successfully stored, false if the bag is full
     */
    @Override
    public boolean store(Gift gift) {
        if (queue.size() >= max) return false;
        queue.addLast(gift);
        return true;
    }


    /**
     * Retrieves and removes the oldest gift in the bag (FIFO order).
     */
    @Override
    public void retrieve() {
        queue.pollFirst();
    }

    /**
     * @return the maximum number of gifts the bag can hold
     */
    @Override
    public int capacity() {
        return max;
    }


    /**
     * @return the current number of gifts stored in the bag
     */
    @Override
    public int size() {
        return queue.size();
    }



    /**
     * Returns a snapshot of all currently stored gifts.
     *
     * @return a collection of all gifts in the bag
     */
    @Override
    public Collection<Gift> peekAll() {

        return new ArrayList<>(queue);
    }



    /**
     * Removes a specific gift from the bag.
     *
     * @param gift the gift to remove
     * @return true if the gift was found and removed, false otherwise
     */
    @Override
    public boolean remove(Gift gift) {
        return queue.remove(gift);
    }
}
