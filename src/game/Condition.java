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
    boolean test(Actor listener, Actor speaker, GameMap map);

    default Condition and(Condition other) {
        Objects.requireNonNull(other);
        return (l,s,m) -> test(l,s,m) && other.test(l,s,m);
    }
    default Condition or(Condition other) {
        Objects.requireNonNull(other);
        return (l,s,m) -> test(l,s,m) || other.test(l,s,m);
    }
    default Condition negate() {
        return (l,s,m) -> !test(l,s,m);
    }

    static Condition always() {
        return (l,s,m) -> true;
    }



    /** Farmer’s HP < threshold */
    static Condition listenerHpBelow(int hp) {
        return (l,s,m) -> {
            Integer h = l.getAttribute(BaseActorAttributes.HEALTH);
            return h != null && h < hp;
        };
    }

    /** Farmer’s balance < runes */
    static Condition listenerBalanceBelow(int runes) {
        return (l,s,m) -> l.getBalance() < runes;
    }

    /** Farmer’s inventory is empty */
    static Condition listenerInventoryEmpty() {
        return (l,s,m) -> l.getItemInventory().isEmpty();
    }

    /** speaker is adjacent to any tile with the given status (e.g. Blight) */
    static Condition speakerAdjacentTo(Status status) {
        return (l,s,m) ->
                m.locationOf(s).getExits().stream()
                        .anyMatch(e -> e.getDestination()
                                .getGround()
                                .hasCapability(status));
    }

    static Condition targetHpAbove(int hp) {
        return (self, other, map) -> {
            Integer h = other.getAttribute(BaseActorAttributes.HEALTH);
            return h!=null && h>hp;
        };
    }



}
