package game.affection;

import java.util.ArrayDeque;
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
    public Gift retrieve() {
        return queue.pollFirst();
    }

    @Override
    public int capacity() {
        return max;
    }

    @Override
    public int size() {
        return queue.size();
    }
}
