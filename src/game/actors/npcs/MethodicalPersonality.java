package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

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
