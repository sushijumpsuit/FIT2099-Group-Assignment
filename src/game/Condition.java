package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;


import java.util.Objects;


@FunctionalInterface
public interface Condition<T> {
    boolean test(T subject, GameMap map);

}
