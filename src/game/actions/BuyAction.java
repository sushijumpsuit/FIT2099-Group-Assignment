package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.conditions.BalanceCondition;
import game.enums.Comparison;
import game.interfaces.Tradable;

public class BuyAction extends Action {

    private Actor seller;
    private Tradable weapon;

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

        if(new BalanceCondition(Comparison.LESS_THAN,price).test(buyer,map)){
            return buyer + " doesn't have enough runes to buy" + weapon;
        }

        buyer.deductBalance(price);
        Tradable newWeapon = weapon.createCopy();
        newWeapon.addToInventory(buyer);
        newWeapon.applyingPurchaseEffect(buyer, seller, map);

        return buyer + " buys " + weapon + " from "+ seller + " for " + price + " runes ";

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
