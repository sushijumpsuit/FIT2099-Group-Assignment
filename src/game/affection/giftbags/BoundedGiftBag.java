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

    public BoundedGiftBag(int maxCapacity) {
        this.max = maxCapacity;
    }

    @Override
    public boolean store(Gift gift) {
        if (queue.size() >= max) return false;
        queue.addLast(gift);
        return true;
    }


    @Override
    public void retrieve() {
        queue.pollFirst();
    }

    @Override
    public int capacity() {
        return max;
    }

    @Override
    public int size() {
        return queue.size();
    }

    @Override
    public Collection<Gift> peekAll() {

        return new ArrayList<>(queue);
    }


    @Override
    public boolean remove(Gift gift) {
        return queue.remove(gift);
    }
}
