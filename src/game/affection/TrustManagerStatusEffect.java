package game.affection;

import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.affection.gifts.Gift;

import java.util.*;

/**
 * Tracks Gleamheart’s trust (0–100), remembers the last 5 Gift objects,
 * decays over time, and unlocks recipes.
 */
public class TrustManagerStatusEffect extends StatusEffect implements TrustManager{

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
     * Records a gift: applies its effect, stores it, and evicts the oldest gift if over 5.
     *
     * @param gift the gift to process
     */
    public void recordGift(Gift gift) {
        gift.applyTo(this);
        recentGifts.addLast(gift);
        if (recentGifts.size() > 5) {
            recentGifts.removeFirst();
        }
    }


    /**
     * Adjusts trust by the given amount, clamped between 0 and 100.
     *
     * @param delta change in trust (can be positive or negative)
     */
    public void changeTrust(int delta) {
        trust = Math.max(0, Math.min(100, trust + delta));
    }

    /**
     * Unlocks a crafting recipe, stored by its name.
     *
     * @param recipe name of the recipe to unlock
     */
    public void unlockRecipe(String recipe) {
        unlockedRecipes.add(recipe);
    }



    /**
     * Invoked every game turn. Decreases trust by 5 every 10 turns.
     *
     * @param location actor's location
     * @param actor    the actor who owns this status effect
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
