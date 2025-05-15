package game;

public interface Tradable {

    /**
     *
     * price getter
    */
    int getPrice();

    /**
     *
     * purchasing effect
     * */
    void applyingPurchaseEffect();

    /**
     * mark the merchants that can sell the weapon
     * */
    boolean canBeSoldBy();
}
