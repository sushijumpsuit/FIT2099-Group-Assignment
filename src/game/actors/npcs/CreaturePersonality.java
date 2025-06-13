package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Represents a creature's personality - how it makes decisions and thinks
 *  which is an object with identity , state, and behaviour
 *  Each personality represents a different way of being and thinking
 * @author shanwu zhang
 */
public interface CreaturePersonality {
    /**
     * The personality decides what this creature should do right now.
     * This is the creature's decision-making process based on its nature.
     * @param creature The creature whose personality this is
     * @param map The world the creature perceives
     * @return The action this personality decides to take
     */
    Action decideAction(SentientCreature creature, GameMap map);

    /**
     * Each personality has an identity and can describe itself.
     * @return A description of this personality type
     */
    String getPersonalityType();

    /**
     * Personalities can learn and adapt from experiences.
     * This gives the personality state and the ability to grow.
     * @param actionSucceeded Whether the last action was successful
     */
    void experienceOutcome(boolean actionSucceeded);
}