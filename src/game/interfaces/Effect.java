package game.interfaces;

/**
 * Represents an effect that can be applied to a target in the game.
 * Effects provide a way to encapsulate and reuse game state change logic.
 *
 * @author Jia Qian Chow
 *
 *
 * @param <T> The type of target this effect can be applied to (e.g., Actor, Location)
 */
public interface Effect<T> {
    /**
     * Applies this effect to the specified target.
     *
     * @param target The target to which the effect should be applied
     */
    void apply(T target);
}
