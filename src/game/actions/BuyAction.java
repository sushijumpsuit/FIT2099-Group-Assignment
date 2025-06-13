package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.conditions.BalanceBelowCondition;
import game.interfaces.Tradable;

/**
 * An action for buying an item from a merchant.
 * Handles the transaction process including balance checking,
 * payment, inventory management, and purchase effects.
 *
 * @author Shanwu Zhang
 */
public class BuyAction extends Action {

    private Actor seller;
    private Tradable weapon;

    /**
     * Constructor for the BuyAction.
     *
     * @param seller The merchant selling the item
     * @param item The tradable item being purchased
     */
    public BuyAction(Actor seller, Tradable item){
        this.weapon = item;
        this.seller = seller;
    }
    /**
     * Perform the Action.
     *
     * @param buyer The actor performing the action.
     * @param map   The map the actor is on.
     * @return a description of what happened (the result of the action being performed) that can be displayed to the user.
     */
    @Override
    public String execute(Actor buyer, GameMap map) {
        int price = weapon.getPrice(seller);

        Location locActor = map.locationOf(buyer);
        if(new BalanceBelowCondition(price).appliesTo(buyer,locActor, map)){
            return buyer + " doesn't have enough runes to buy" + weapon;
        }

        buyer.deductBalance(price);
        Tradable newWeapon = weapon.createCopy();
        newWeapon.addToInventory(buyer);
        newWeapon.applyingPurchaseEffect(buyer, seller, map);

        return buyer + " buys " + weapon + " from "+ seller + " for " + price + " runes " + " [ Current Balance: " + buyer.getBalance() + " runes ]";

    }

    /**
     * Describe what action will be performed if this Action is chosen in the menu.
     *
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " buys " + weapon + " from "+ seller + " for " + weapon.getPrice(seller )+ " runes ";

    }
}
