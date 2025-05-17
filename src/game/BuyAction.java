package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class BuyAction extends Action {

    private Actor seller;
    private TradableWeapon item;

    public BuyAction(Actor seller, TradableWeapon item){
        this.item = item;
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
        int price = item.getPrice(seller);

        if(new BalanceBelowCondition(price).test(buyer,map)){
            return buyer + " doesn't have enough runes to buy" + item;
        }

        buyer.deductBalance(price);

        buyer.addItemToInventory(item);
        item.applyingPurchaseEffect(buyer, seller, map);

        return buyer + " buys " + item + " from "+ seller + " for " + price + " runes ";

    }

    /**
     * Describe what action will be performed if this Action is chosen in the menu.
     *
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " buys " + item + " from "+ seller + " for " + item.getPrice(seller )+ " runes ";

    }
}
