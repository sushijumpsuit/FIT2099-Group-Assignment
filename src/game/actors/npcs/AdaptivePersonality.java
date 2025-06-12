package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * An adaptive, learning personality.
 * This creature learns from experience and adapts its decision-making.
 * It remembers what works and gradually favors successful instincts.
 * This is a personality that GROWS and EVOLVES - true object with state.
 * Represents intelligent creatures that learn and improve over time.
 * @author shanwu zhang
 */
public class AdaptivePersonality implements CreaturePersonality{

    private Map<Class<? extends Behaviour>, Double> instinctPreferences;
    private final Random random = new Random();
    private int totalExperiences = 0;
    private Behaviour lastUsedInstinct;

    public AdaptivePersonality() {
        this.instinctPreferences = new HashMap<>();
    }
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
        List<Behaviour> instincts = creature.getInstincts();

        if (instincts.isEmpty()) {
            return null;
        }

        // This personality adapts - it favors instincts that have worked before
        // This is how adaptive creatures learn and grow from experience
        Behaviour chosenInstinct = selectBasedOnExperience(instincts);
        lastUsedInstinct = chosenInstinct;

        return chosenInstinct.getAction(creature, map);
    }

    /**
     * This personality's unique way of thinking - it weighs options based on experience.
     * This is how THIS personality makes decisions - not an external algorithm.
     */
    private Behaviour selectBasedOnExperience(List<Behaviour> instincts) {
        // Calculate total preference weight
        double totalWeight = 0;
        for (Behaviour instinct : instincts) {
            totalWeight += getPreference(instinct);
        }

        if (totalWeight == 0) {
            return instincts.get(0); // Fallback
        }

        // Select based on weighted preference
        double randomValue = random.nextDouble() * totalWeight;
        double currentWeight = 0;

        for (Behaviour instinct : instincts) {
            currentWeight += getPreference(instinct);
            if (randomValue <= currentWeight) {
                return instinct;
            }
        }

        return instincts.get(0); // Fallback
    }

    private double getPreference(Behaviour instinct) {
        return instinctPreferences.getOrDefault(instinct.getClass(), 1.0);
    }

    /**
     * Each personality has an identity and can describe itself.
     *
     * @return A description of this personality type
     */
    @Override
    public String getPersonalityType() {
        return String.format("Adaptive (%d experiences)", totalExperiences);
    }

    /**
     * Personalities can learn and adapt from experiences.
     * This gives the personality state and the ability to grow.
     *
     * @param actionSucceeded Whether the last action was successful
     */
    @Override
    public void experienceOutcome(boolean actionSucceeded) {
        totalExperiences++;

        if (lastUsedInstinct != null) {
            Class<? extends Behaviour> instinctType = lastUsedInstinct.getClass();
            double currentPreference = getPreference(lastUsedInstinct);

            // This personality learns and adapts its preferences
            if (actionSucceeded) {
                instinctPreferences.put(instinctType, currentPreference * 1.1); // Increase preference
            } else {
                instinctPreferences.put(instinctType, currentPreference * 0.9); // Decrease preference
            }
        }
    }
}
