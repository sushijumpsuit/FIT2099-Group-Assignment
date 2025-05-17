package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.effect.PurchaseEffect;

public class PurchaseEffects {

    public static PurchaseEffect healBuyer(int amount){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                buyer.heal(amount);
            }
        };
    }

    public static PurchaseEffect damagerBuyer(int amount){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                buyer.hurt(amount);
            }
        };
    }

    public static PurchaseEffect increaseMaxHealth(int amount){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                buyer.modifyAttributeMaximum(
                        BaseActorAttributes.HEALTH,
                        ActorAttributeOperations.INCREASE,
                        amount);
            }
        };
    }


    public static PurchaseEffect increaseMaxStamina(int amount){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                buyer.modifyAttributeMaximum(
                        BaseActorAttributes.STAMINA,
                        ActorAttributeOperations.INCREASE,
                        amount);
            }
        };
    }

    public static PurchaseEffect restoreStamina(int amount){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                buyer.modifyAttribute(
                        BaseActorAttributes.STAMINA,
                        ActorAttributeOperations.INCREASE,
                        amount);
            }
        };
    }

    //spawn a golden beetle


    //spawn an omen sheep near Sellen


    public static PurchaseEffect combine(PurchaseEffect... effects){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
               for (PurchaseEffect effect : effects){
                   effect.apply(buyer, map);
               }

            }
        };
    }

}
