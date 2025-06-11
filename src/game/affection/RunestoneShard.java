package game.affection;

public class RunestoneShard implements Gift {
    @Override
    public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(+20);
        tm.unlockRecipe("Stoneward Ward");
    }

    @Override
    public String toString() {
        return "Runestone Shard";
    }
}
