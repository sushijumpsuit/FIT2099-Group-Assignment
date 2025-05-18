package game.actors.npcs.merchants;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import game.interfaces.Tradable;

/**
 * Interface for actors that can sell tradable items.
 * Defines the contract for merchant functionality in the game.
 *
 * @author Shanwu Zhang
 */
public interface Merchant {
    /**
     * Gets a list of buying actions for the available items this merchant sells.
     *
     * @param buyer The actor who wants to buy items
     * @return ActionList containing BuyActions for this merchant's inventory
     */
    ActionList getBuyAction(Actor buyer);

    /**
     * Checks if this merchant can sell a specific tradable item.
     *
     * @param item The tradable item to check
     * @return true if this merchant can sell the item, false otherwise
     */
    boolean canSell(Tradable item);
}