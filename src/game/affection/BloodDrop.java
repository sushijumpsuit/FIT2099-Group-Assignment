package game.affection;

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
