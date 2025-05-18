package game.actors;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Interface for actors capable of reproduction.
 *
 * @author Jia Qian Chow
 */
public interface Reproduce {

    /**
     * Creates a new actor as an offspring of the reproductive entity.
     *
     * @return A new Actor instance representing the offspring
     */
    Actor reproduce();
}
