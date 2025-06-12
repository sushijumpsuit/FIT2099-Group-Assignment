package game.affection.giftbags;

import game.affection.gifts.Gift;

import java.util.Collection;

/** A simple FIFO bag for holding gifts. */
public interface GiftBagInterface {
    boolean store(Gift gift);
    void retrieve();
    int capacity();

    int size();

    Collection<Gift> peekAll();

    // in GiftBagInterface
    boolean remove(Gift gift);



}
