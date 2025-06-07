package game;


public class HealthBread implements Gift {

    private static final int TRUST = 30;
    private static final String RECIPE = "Moonlit Balm";



    @Override public String getName()    { return "Health Seed"; }
    @Override public void applyTo(TrustManagerStatusEffect tm) {
        tm.changeTrust(30);
        tm.unlockRecipe("Moonlit Balm");
    }


    @Override
    public String toString() {
        return String.format("%s (+%d trust → unlocks “%s”)", getName(), TRUST, RECIPE);
    }


}
