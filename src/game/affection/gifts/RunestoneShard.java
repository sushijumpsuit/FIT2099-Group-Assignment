package game.affection.gifts;

import game.affection.TrustManagerStatusEffect;
import game.affection.gifts.Gift;

public class RunestoneShard implements Gift {
    @Override
    public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(+20);
        tm.unlockRecipe("Stoneward Ward");
    }

    @Override
    public String getName() {
        return "Runestone Shard";
    }
}
