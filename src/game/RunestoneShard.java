package game;


public class RunestoneShard implements Gift {


    private static final int TRUST = 20;
    private static final String RECIPE = "Stoneward Ward";


    @Override public String getName()   { return "Runestone Shard"; }
    @Override public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(20);
        tm.unlockRecipe("Stoneward Ward");
    }

    @Override
    public String toString() {
        return String.format("%s (+%d trust → unlocks “%s”)", getName(), TRUST, RECIPE);
    }
}
