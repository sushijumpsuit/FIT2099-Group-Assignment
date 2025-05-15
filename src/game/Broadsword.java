package game;

public class Broadsword extends WeaponItem implements Tradable {
    /**
     * Constructor.
     */
    public Broadsword() {
        super("Broadsword", 'b',30, "slashes", 50);
    }


    @Override
    public int getPrice() {
        return 0;
    }

    @Override
    public void applyingPurchaseEffect() {

    }

    @Override
    public boolean canBeSoldBy() {
        return false;
    }
}
