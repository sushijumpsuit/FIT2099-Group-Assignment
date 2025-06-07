// src/game/TrustManagerStatusEffect.java
package game;

import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

/**
 * Manages Gleamheart’s trust (0–100), 5‐gift memory, 10‐turn decay, unlocked recipes.
 */
public class TrustManagerStatusEffect extends StatusEffect {
    private static final int MAX_TRUST = 100;
    private static final int MIN_TRUST = 0;
    private static final int DECAY_INTERVAL = 10;
    private static final int MAX_MEM_SIZE = 5;

    private int trust = 0;
    private int decayTimer = DECAY_INTERVAL;
    private final Deque<Gift> recentGifts = new ArrayDeque<>();
    private final Set<String> unlockedRecipes = new HashSet<>();

    public TrustManagerStatusEffect() {
        super("GleamheartTrust");
    }

    /** Returns current trust (0–100). */
    public int getTrust() {
        return trust;
    }

    /**
     * Push a gift into memory (evict oldest if needed), then let it apply itself.
     */
    public void recordGift(Gift gift) {
        if (recentGifts.size() == MAX_MEM_SIZE) {
            recentGifts.removeFirst();
        }
        recentGifts.addLast(gift);
        // The Gift knows *how* to apply itself:
        gift.applyTo(this);
    }

    @Override
    public void tick(Location location, Actor actor) {
        if (--decayTimer <= 0) {
            changeTrust(-5);
            decayTimer = DECAY_INTERVAL;
        }
    }

    /** Adjust trust by delta, clamped to [MIN,MAX]. */
    public void changeTrust(int delta) {
        trust = Math.max(MIN_TRUST, Math.min(MAX_TRUST, trust + delta));
    }

    /** Unlock a recipe name. */
    public void unlockRecipe(String name) {
        unlockedRecipes.add(name);
    }

    /** Reveal all unlocked recipes to console (placeholder). */
    public void revealAllRecipes() {
        unlockedRecipes.forEach(r -> System.out.println("Unlocked recipe: " + r));
    }
}
