package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 *
 * This class implements the "standard way" of behavior selection as mentioned in A3 REQ1.
 * It represents creatures that prioritize behaviors in a systematic manner, continuing
 * the approach from Assignments 1 and 2.
 *
 * REQ1 Requirement Context:
 * "Some creature instances (spirit goats, omen sheep, and golden beetles) will continue
 * to prioritize behaviour on a particular turn. However, some instances will instead
 * choose a behaviour at random."
 *
 * This class handles the "prioritize behaviour" part - it goes through behaviors in order
 * until finding a valid one to execute.
 *
 * Design Pattern: Strategy Pattern
 * - CreaturePersonality is the strategy interface
 * - MethodicalPersonality is one concrete strategy
 * - SentientCreature uses the strategy to make decisions
 *
 * @author shanwu zhang
 * @see ImpulsivePersonality for the random behavior selection implementation
 * @see AdaptivePersonality for the learning-based behavior selection
 * @see SentientCreature for the context that uses these personalities
 */
public class MethodicalPersonality implements CreaturePersonality{

    private int successfulActions = 0;
    private int totalActions = 0;

    /**
     * The personality decides what this creature should do right now.
     * This is the creature's decision-making process based on its nature.
     *
     * @param creature The creature whose personality this is
     * @param map      The world the creature perceives
     * @return The action this personality decides to take
     */
    @Override
    public Action decideAction(SentientCreature creature, GameMap map) {
        totalActions++;

        // This personality thinks systematically - considers each option in order
        // This is how methodical creatures naturally think and make decisions
        for (Behaviour instinct : creature.getInstincts()) {
            Action possibleAction = instinct.getAction(creature, map);
            if (possibleAction != null) {
                return possibleAction;
            }
        }
        return null;
    }

    /**
     * Each personality has an identity and can describe itself.
     *
     * @return A description of this personality type
     */
    @Override
    public String getPersonalityType() {
        double successRate = totalActions > 0 ? (double) successfulActions / totalActions : 0;
        return String.format("Methodical (%.1f%% success)", successRate * 100);
    }

    /**
     * Personalities can learn and adapt from experiences.
     * This gives the personality state and the ability to grow.
     *
     * @param actionSucceeded Whether the last action was successful
     */
    @Override
    public void experienceOutcome(boolean actionSucceeded) {
        if (actionSucceeded) {
            successfulActions++;
        }
        // Methodical personalities are consistent - they don't change their approach
        // They remain systematic and thorough regardless of outcomes
    }
}
