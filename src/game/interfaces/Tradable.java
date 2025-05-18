package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for items that can be traded with merchants.
 * Implements a flexible system for items to be purchased from different merchants
 * with varying prices and effects.
 *
 * @author Shanwu Zhang
 */
public interface Tradable {
    /**
     * Gets the price of this tradable item from a specific merchant.
     *
     * @param merchant The merchant selling the item
     * @return The price in runes
     */
    int getPrice(Actor merchant);

    /**
     * Applies effects that occur when this item is purchased.
     *
     * @param buyer The actor buying the item
     * @param seller The merchant selling the item
     * @param map The current game map
     */
    void applyingPurchaseEffect(Actor buyer, Actor seller, GameMap map);

    /**
     * Checks if this item can be sold by a specific merchant.
     *
     * @param merchant The merchant to check
     * @return true if the merchant can sell this item, false otherwise
     */
    boolean canBeSoldBy(Actor merchant);

    /**
     * Creates a copy of this tradable item.
     * Used when purchasing to give a new instance to the buyer.
     *
     * @return A new instance of this tradable item
     */
    Tradable createCopy();

    /**
     * Adds this item to the buyer's inventory.
     *
     * @param buyer The actor buying the item
     */
    void addToInventory(Actor buyer);
}