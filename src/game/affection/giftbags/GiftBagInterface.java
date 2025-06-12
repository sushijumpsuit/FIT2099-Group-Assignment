package game.affection.giftbags;

import game.affection.gifts.Gift;

import java.util.Collection;

/** A simple FIFO bag for holding gifts. */
public interface GiftBagInterface {

    /**
     *
     *
     * @param gift
     * @return
     */
    boolean store(Gift gift);


    void retrieve();
    int capacity();

    int size();


    /**
     *
     * @return
     */
    Collection<Gift> peekAll();

    /**
     *
     * @param gift
     * @return
     */
    boolean remove(Gift gift);



}
