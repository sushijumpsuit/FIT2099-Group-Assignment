package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A pure predicate on (listener, speaker, map).
 */
public interface Condition<T> {
    boolean test(T subject, GameMap map);

}
