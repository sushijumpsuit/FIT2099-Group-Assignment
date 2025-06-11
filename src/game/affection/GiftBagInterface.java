package game.affection;

import java.util.Collection;
import java.util.List;
import java.util.Queue;

/** A simple FIFO bag for holding gifts. */
public interface GiftBagInterface {
    boolean store(Gift gift);
    Gift retrieve();
    int capacity();

    int size();

    Collection<Gift> peekAll();

    // in GiftBagInterface
    boolean remove(Gift gift);



}
