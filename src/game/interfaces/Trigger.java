// file: game/condition/Trigger.java
package game.interfaces;

import edu.monash.fit2099.engine.positions.GameMap;

/** Knows when to fire (test) and what to do (fire). */
public interface Trigger<T> {
    boolean test(T subject, GameMap map);
    void    fire(T subject);
}
