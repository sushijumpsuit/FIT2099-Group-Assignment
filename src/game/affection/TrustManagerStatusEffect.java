package game.affection;

import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

/**
 * Tracks Gleamheart’s trust (0–100), remembers the last 5 Gift objects,
 * decays over time, and unlocks recipes.
 */
public class TrustManagerStatusEffect extends StatusEffect {

    private int trust = 0;
    private final Deque<Gift> recentGifts = new ArrayDeque<>();
    private int decayTimer = 10;
    private final Set<String> unlockedRecipes = new HashSet<>();
    private int turn = 0;

    public TrustManagerStatusEffect() {
        super("GleamheartTrust");
    }

    /** @return current trust [0..100] */
    public int getTrust() {
        return trust;
    }

    /**
     * Record a new gift, apply its effect, and keep only the last 5 gifts.
     */
    public void recordGift(Gift gift) {
        gift.applyTo(this);
        recentGifts.addLast(gift);
        if (recentGifts.size() > 5) {
            recentGifts.removeFirst();
        }
    }

    /** Adjust trust by delta, clamped to [0..100]. */
    public void changeTrust(int delta) {
        trust = Math.max(0, Math.min(100, trust + delta));
    }

    /** Unlock a recipe by name. */
    public void unlockRecipe(String recipe) {
        unlockedRecipes.add(recipe);
    }

    /** @return all recipes unlocked so far. */
    public Set<String> revealableRecipes() {
        return Set.copyOf(unlockedRecipes);
    }

    /**
     * Called every turn by the engine (with location & actor).
     * Decays trust by 5 every 10 turns.
     */
    @Override
    public void tick(Location location, Actor actor) {
        turn++;
        if (--decayTimer <= 0) {
            changeTrust(-5);
            decayTimer = 10;
        }
    }
}
