package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;


import java.util.Objects;

/**
 * A reusable predicate on (listener, speaker, map).
 * Includes ALL your standard world‐state checks as static factories,
 * plus and()/or()/negate() to compose arbitrarily.
 */
@FunctionalInterface
public interface Condition {
    boolean test(Actor actor, GameMap map);

}
