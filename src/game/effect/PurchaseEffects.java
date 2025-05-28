package game.effect;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actors.npcs.GoldenBeetle;
import game.actors.npcs.OmenSheep;
import game.actors.npcs.merchants.MerchantType;

/**
 * Utility class providing common purchase effects.
 * Contains factory methods for creating various purchase effects and combining them.
 *
 * @author Shanwu Zhang
 */
public class PurchaseEffects {

    /**
     * Creates a purchase effect that heals the buyer.
     *
     * @param amount The amount to heal
     * @return A purchase effect that heals the buyer
     */
    public static PurchaseEffect healBuyer(int amount){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                buyer.heal(amount);
            }
        };
    }

    /**
     * Creates a purchase effect that damages the buyer.
     *
     * @param amount The amount of damage to deal
     * @return A purchase effect that damages the buyer
     */
    public static PurchaseEffect damagerBuyer(int amount){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                buyer.hurt(amount);
            }
        };
    }

    /**
     * Creates a purchase effect that increases the buyer's maximum health.
     *
     * @param amount The amount to increase maximum health by
     * @return A purchase effect that increases maximum health
     */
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

    /**
     * Creates a purchase effect that increases the buyer's maximum stamina.
     *
     * @param amount The amount to increase maximum stamina by
     * @return A purchase effect that increases maximum stamina
     */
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

    /**
     * Creates a purchase effect that restores the buyer's stamina.
     *
     * @param amount The amount of stamina to restore
     * @return A purchase effect that restores stamina
     */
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

    public static PurchaseEffect spawnGoldenBeetle(){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
                GoldenBeetle beetle = new GoldenBeetle();
                Location buyerLocation = map.locationOf(buyer);

                for (Exit exit: buyerLocation.getExits()){
                    Location destination = exit.getDestination();
                    if(destination.canActorEnter(beetle) && !destination.containsAnActor()){
                        destination.addActor(beetle);
                        return;
                    }
                }

                if(buyerLocation.canActorEnter(beetle) && !buyerLocation.containsAnActor()){
                    buyerLocation.addActor(beetle);
                }
            }
        };
    }



    /**
     * Creates a purchase effect that spawns an Omen Sheep near Sellen.
     *
     * @return A purchase effect that spawns an Omen Sheep
     */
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

    /**
     * Creates a purchase effect that combines multiple effects into one.
     *
     * @param effects The effects to combine
     * @return A purchase effect that applies all provided effects
     */
    public static PurchaseEffect combine(PurchaseEffect... effects){
        return new PurchaseEffect() {
            @Override
            public void apply(Actor buyer, GameMap map) {
               for (PurchaseEffect effect : effects){
                   effect.apply(buyer, map);

                   if(!buyer.isConscious()){
                        buyer.unconscious(map);
                   }
               }

            }
        };
    }

}
