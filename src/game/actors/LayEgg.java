package game.actors;

import game.items.Egg;

/**
 * Interface for actors capable of laying eggs.
 * Implementing classes must provide logic for creating eggs with appropriate behaviours.
 *
 * @author Jia Qian Chow
 */
public interface LayEgg {
    /**
     * Creates and returns a new egg with all necessary hatching and consumption rules.
     *
     * @return An Egg object
     */
    Egg layEgg ();
}
