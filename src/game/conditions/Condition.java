package game.conditions;

import edu.monash.fit2099.engine.positions.GameMap;




@FunctionalInterface
public interface Condition<T> {
    boolean test(T subject, GameMap map);

}
