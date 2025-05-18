package game.actors.npcs.merchants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.effect.PurchaseEffect;

/**
 * Represents an effect that occurs when an item is purchased from a specific merchant.
 * Encapsulates both a price and a purchase effect.
 *
 * @author Shanwu Zhang
 */
public class MerchantEffect {
    private int price;
    private PurchaseEffect effect;

    /**
     * Constructor for a merchant effect.
     *
     * @param price The price of the item from this merchant
     * @param effect The effect to apply when purchased from this merchant
     */
    public MerchantEffect(int price, PurchaseEffect effect){
        this.price = price;
        this.effect = effect;
    }

    /**
     * Gets the price of the item from this merchant.
     *
     * @return The price in runes
     */
    public int getPrice(){
        return price;
    }

    /**
     * Applies the purchase effect to the buyer.
     *
     * @param buyer The actor buying the item
     * @param map The current game map
     */
    public void applyTo(Actor buyer, GameMap map){
        effect.apply(buyer, map);
    }


}
