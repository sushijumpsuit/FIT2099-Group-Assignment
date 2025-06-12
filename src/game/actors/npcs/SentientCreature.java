package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.List;

/**
 * A creature that has consciousness, personality, and makes its own decisions.
 * This is a REAL object with identity, state, and responsibility.
 * It KNOWS how to live, think, and act based on its personality.
 */
public abstract class SentientCreature extends Actor {
    private final CreaturePersonality personality;
    private final List<Behaviour> instincts;
    private Action lastAction;
    private boolean lastActionSucceeded;

    /**
     * Creates a sentient creature with a specific personality.
     * The personality IS part of the creature's identity.
     */
    protected SentientCreature(String name, char displayChar, int hitPoints,
                               CreaturePersonality personality) {
        super(name, displayChar, hitPoints);
        this.personality = personality;
        this.instincts = new ArrayList<>();
        this.lastActionSucceeded = true;
    }

    /**
     * Adds an instinct (capability) to this creature.
     * Instincts are what the creature CAN do, personality decides what it WILL do.
     */
    protected void addInstinct(Behaviour instinct) {
        instincts.add(instinct);
    }

    /**
     * The creature's available instincts/capabilities.
     * Protected - this is part of the creature's internal nature.
     */
    public List<Behaviour> getInstincts() {
        return new ArrayList<>(instincts); // Defensive copy
    }

    /**
     * The creature thinks and decides what to do.
     * This delegates to the creature's personality - this IS the creature thinking.
     */

    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        // Let the personality learn from the last action
        if (lastAction != null) {
            personality.experienceOutcome(lastActionSucceeded);
        }

        // Handle creature-specific lifecycle (implemented in subclasses)
        if (!isAlive(map)) {
            return new DoNothingAction();
        }

        // The creature's personality decides what to do
        Action chosenAction = personality.decideAction(this, map);

        // Remember this decision for learning
        lastAction = chosenAction;
        lastActionSucceeded = (chosenAction != null);

        return chosenAction != null ? chosenAction : new DoNothingAction();
    }

    /**
     * Template method for subclasses to handle their lifecycle.
     * @param map The game map
     * @return true if the creature should continue living
     */
    protected abstract boolean isAlive(GameMap map);

    /**
     * Describes this creature including its personality.
     * The personality is part of the creature's identity.
     */
    @Override
    public String toString() {
        return super.toString() + " (" + personality.getPersonalityType() + ")";
    }
}