package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.List;
import java.util.Random;

/**
 * An impulsive, spontaneous personality (REQ1 behavior).
 * This creature acts on whims and impulses - makes random choices.
 * When it fails, it doesn't try alternatives - it just accepts failure.
 * This is NOT an algorithm - it's a temperament and way of being.
 * Represents creatures that are spontaneous, unpredictable, and live in the moment.
 * @author shanwuzhang
 */
public class ImpulsivePersonality implements CreaturePersonality{
    private final Random random = new Random();
    private int impulsiveActions = 0;
    private int successfulImpulses = 0;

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

        impulsiveActions++;

        // This personality acts impulsively - picks random instinct and goes with it
        // This is how impulsive creatures naturally think - they follow their whims
        Behaviour chosenInstinct = instincts.get(random.nextInt(instincts.size()));
        Action impulse = chosenInstinct.getAction(creature, map);

        // If the impulse doesn't work out, this personality just accepts it
        // No systematic trying of alternatives - that's not this personality's way
        // REQ1 requirement: random selection, do nothing if invalid
        return impulse;
    }

    /**
     * Each personality has an identity and can describe itself.
     *
     * @return A description of this personality type
     */
    @Override
    public String getPersonalityType() {
        double successRate = impulsiveActions > 0 ? (double) successfulImpulses / impulsiveActions : 0;
        return String.format("Impulsive (%.1f%% success)", successRate * 100);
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
            successfulImpulses++;
        }

    }
}
