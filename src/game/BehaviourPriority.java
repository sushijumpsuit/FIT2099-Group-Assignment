package game;

/**
 * Defines the priority order for NPC behaviors.
 * Lower ordinal values indicate higher priority.
 */
public enum BehaviourPriority {
    ATTACK,      // Highest priority - attack if possible
    FOLLOW,      // Follow target if present
    WANDER;      // Lowest priority - wander if nothing else to do


    /**
     * Get the numeric priority value for sorting
     * @return the numeric priority value (lower = higher priority)
     */
    public int getValue() {
        return this.ordinal(); // Multiply by 100 to leave space for custom priorities between standard ones
    }
}