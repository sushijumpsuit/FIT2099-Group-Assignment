package game.actors.npcs.merchants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.effect.PurchaseEffect;

/**
 * Effect occurs when an item is purchased from the specific merchant
 * */
public class MerchantEffect {
    private int price;
    private PurchaseEffect effect;

    public MerchantEffect(int price, PurchaseEffect effect){
        this.price = price;
        this.effect = effect;
    }

    public int getPrice(){
        return price;
    }

    public void applyTo(Actor buyer, GameMap map){
        effect.apply(buyer, map);
    }


}
