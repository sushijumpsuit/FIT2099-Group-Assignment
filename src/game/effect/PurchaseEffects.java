package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.npcs.OmenSheep;
import game.actors.npcs.merchants.MerchantType;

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
    public static PurchaseEffect spawnSheepNearSellen(){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {

                OmenSheep sheep = new OmenSheep();

                Actor sellen = null;
                Location sellenLocation = null;


                for (int x : map.getXRange()){
                    for (int y : map.getYRange()){
                        Location location = map.at(x,y);
                        Actor actor = location.getActor();
                        if(actor != null && actor.hasCapability(MerchantType.SELLEN) ){
                            sellen = actor;
                            sellenLocation = location;
                            break;
                        }
                    }
                    if (sellen != null) break;
                }

                if(sellenLocation != null){
                    for (Exit exit : sellenLocation.getExits()){
                        Location destination = exit.getDestination();
                        if(destination.canActorEnter(sheep)){
                            destination.addActor(sheep);
                             break;
                        }

                    }
                }
            }
        };
    }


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
