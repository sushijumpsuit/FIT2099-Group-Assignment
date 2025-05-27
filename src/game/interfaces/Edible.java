package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for items that can be consumed by actors.
 * Any class implementing this interface can be consumed by actors with the CAN_EAT capability.
 * Implementing classes define their own consumption effects, such as healing, restoring stamina,
 * or increasing maximum attribute values.
 *
 * @author Jia Qian Chow
 */
public interface Edible {
    /**
     * Defines what happens when this entity is eaten by an actor.
     * Implementations should define specific consumption effects such as:
     * - Increasing/decreasing actor attributes
     * - Modifying maximum attribute values
     * - Applying status effects
     * - Removing the consumed item from inventory
     *
     * @param eater The actor consuming this edible entity
     * @return A description of what happened when the entity was eaten
     */
    String eaten(Actor eater, GameMap map);

}
