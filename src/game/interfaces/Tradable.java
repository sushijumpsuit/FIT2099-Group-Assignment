package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Tradable {

    /**
     * price getter
     * @param merchant : The merchant selling the item
     * @return the price of the item
    */
    int getPrice(Actor merchant);

    /**
     * purchasing effect
     * @param buyer : The actor buying the item
     * @param seller: The merchant selling the item
     * @param map: the game map
     *
     * */
    void applyingPurchaseEffect(Actor buyer, Actor seller, GameMap map);

    /**
     * mark the merchants that can sell the weapon
     * @param merchant : The merchant to check
     * @return true if the merchant can sell this item, fals otherwise
     * */
    boolean canBeSoldBy(Actor merchant);

    Tradable createCopy();

    void addToInventory(Actor buyer);


}
