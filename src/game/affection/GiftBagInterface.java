package game.affection;

/** A simple FIFO bag for holding gifts. */
public interface GiftBagInterface {
    boolean store(Gift gift);
    Gift retrieve();
    int capacity();
    int size();
}
