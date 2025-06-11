package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.effect.PurchaseEffect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A PurchaseEffect that simply holds a list of other PurchaseEffects,
 * applying them in order. If the buyer ever becomes unconscious in the chain,
 * we immediately call buyer.unconscious(map) and stop.
 */
public class CompositePurchaseEffect implements PurchaseEffect {

    private final List<PurchaseEffect> effects = new ArrayList<>();

    /** Construct an empty chain. */
    public CompositePurchaseEffect() { }

    /** Construct a chain pre-populated with one or more effects. */
    public CompositePurchaseEffect(PurchaseEffect... toChain) {
        effects.addAll(Arrays.asList(toChain));
    }

    /** Add another effect to the end of this chain. */
    public void addEffect(PurchaseEffect effect) {
        effects.add(effect);
    }

    @Override
    public void apply(Actor buyer, GameMap map) {
        for (PurchaseEffect e : effects) {
            e.apply(buyer, map);
            if (!buyer.isConscious()) {
                buyer.unconscious(map);
                return;
            }
        }
    }
}
