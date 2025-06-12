package game.affection.gifts;

import game.affection.TrustManagerStatusEffect;
import game.affection.gifts.Gift;

public class BloodDrop implements Gift {
    @Override
    public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(+10);
        tm.unlockRecipe("Sanguine Insight");
    }


    @Override
    public String getName() {
        return "Blood Drop";
    }
}
