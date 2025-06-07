package game;



public class BloodDrop implements Gift {

    private static final int TRUST = 10;
    private static final String RECIPE = "Sanguine Insight";


    @Override public String getName()    { return "Blood Drop"; }
    @Override public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(10);
        tm.unlockRecipe("Sanguine Insight");
    }

    @Override
    public String toString() {
        return String.format("%s (+%d trust, unlocks “%s”)",
                getName(), TRUST, RECIPE);
    }
}
