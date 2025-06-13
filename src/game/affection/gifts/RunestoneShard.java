package game.affection.gifts;

import game.affection.TrustManagerStatusEffect;


public class RunestoneShard implements Gift {


    /**
     * Applies the effects of this gift to the given {@link TrustManagerStatusEffect}.
     * Increases trust by 20 and unlocks a recipe.
     *
     * @param tm the trust manager to apply effects to
     */
    @Override
    public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(20);
        tm.unlockRecipe("Stoneward Ward");
    }


    /**
     * @return the name of the gift
     */
    @Override
    public String getName() {
        return "Runestone Shard";
    }
}
