// file: game/condition/Effect.java
package game;

public interface Effect<T> {
    void apply(T target);
}
