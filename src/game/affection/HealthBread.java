package game.affection;

public class HealthBread implements Gift  {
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
