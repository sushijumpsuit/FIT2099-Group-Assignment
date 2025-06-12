package game.affection.gifts;

import game.affection.TrustManagerStatusEffect;
import game.affection.gifts.Gift;

public class HealthBread implements Gift {
    @Override
    public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(+30);
        tm.unlockRecipe("Moonlit Balm");
    }

    @Override
    public String getName() {
        return "Health Bread";
    }
}
