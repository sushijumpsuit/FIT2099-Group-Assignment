package game.affection.gifts;

import game.affection.TrustManagerStatusEffect;


public class BloodDrop implements Gift {


    /**
     * Applies the effects of this gift to the given {@link TrustManagerStatusEffect}.
     * Increases trust by 10 and unlocks a recipe.
     *
     * @param tm the trust manager to apply effects to
     */
    @Override
    public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(10);
        tm.unlockRecipe("Sanguine Insight");
    }



    /**
     * @return the name of the gift
     */
    @Override
    public String getName() {
        return "Blood Drop";
    }
}
