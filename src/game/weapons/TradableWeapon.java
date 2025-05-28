package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.actors.npcs.merchants.MerchantEffect;
import game.actors.npcs.merchants.MerchantType;
import game.enums.Status;
import game.interfaces.Tradable;
import game.effect.PurchaseEffect;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Abstract base class for weapons that can be traded with merchants.
 * Extends WeaponItem and implements the Tradable interface.
 * Provides a framework for weapons with merchant-specific prices and effects.
 *
 * @author Shanwu Zhang
 */
public abstract class TradableWeapon extends WeaponItem implements Tradable {
    private Map<MerchantType, MerchantEffect> merchantEffects = new HashMap<>();
    private PurchaseEffect baseEffect;
    private int defaultPrice;

    /**
     * Constructor for a tradable weapon.
     *
     * @param name Name of the weapon
     * @param displayChar Character to display for this weapon
     * @param damage Amount of damage this weapon deals
     * @param verb Verb used when attacking with this weapon
     * @param hitRate Probability to hit the target (0-100)
     * @param defaultPrice Default price if no merchant-specific price is set
     * @param baseEffect Effect that always occurs when this weapon is purchased
     */
    public TradableWeapon(String name, char displayChar, int damage, String verb, int hitRate,
                          int defaultPrice, PurchaseEffect baseEffect) {
        super(name, displayChar, damage, verb, hitRate);
        this.defaultPrice = defaultPrice;
        this.baseEffect = baseEffect;
    }

    /**
     * Adds a merchant-specific effect for this weapon.
     *
     * @param type Type of merchant
     * @param price Price when sold by this merchant
     * @param effect Effect to apply when purchased from this merchant
     */
    protected void addMerchantEffect(MerchantType type, int price, PurchaseEffect effect){
        merchantEffects.put(type, new MerchantEffect(price, effect));
    }

    protected MerchantEffect getMerchantEffect(MerchantType type){
        return merchantEffects.get(type);
    }

    protected boolean hasMerchantEffect(MerchantType type){
        return merchantEffects.containsKey(type);
    }

    protected Set<MerchantType> getSupportMerchantTypes() {
        return merchantEffects.keySet();
    }

    /**
     * Gets the price of this item from a specific merchant.
     *
     * @param merchant The merchant selling the item
     * @return The price in runes
     */
    @Override
    public int getPrice(Actor merchant) {
        for (MerchantType type : MerchantType.values()){
            if(merchant.hasCapability(type) && merchantEffects.containsKey(type)){
                return merchantEffects.get(type).getPrice();
            }
        }
        return defaultPrice;
    }

    /**
     * Applies effects that occur when this item is purchased.
     *
     * @param buyer The actor buying the item
     * @param seller The merchant selling the item
     * @param map The current game map
     */
    @Override
    public void applyingPurchaseEffect(Actor buyer, Actor seller, GameMap map) {
// Apply base effect
        baseEffect.apply(buyer, map);



// Apply merchant-specific effect
        for (MerchantType type: MerchantType.values()){
            if(seller.hasCapability(type) && merchantEffects.containsKey(type)){
                merchantEffects.get(type).applyTo(buyer, map);
                break;
            }
        }
    }

    /**
     * Checks if this item can be sold by a specific merchant.
     *
     * @param merchant The merchant to check
     * @return true if the merchant can sell this item, false otherwise
     */
    @Override
    public boolean canBeSoldBy(Actor merchant) {
        for (MerchantType type : MerchantType.values()){
            if(merchant.hasCapability(type) && merchantEffects.containsKey(type)){
                return true;
            }
        }
        return false;
    }

    /**
     * Creates a copy of this tradable item.
     * Each weapon must implement this to return a new instance.
     *
     * @return A new instance of this tradable item
     */
    @Override
    public abstract Tradable createCopy();

    /**
     * Adds this item to the buyer's inventory.
     *
     * @param buyer The actor buying the item
     */
    @Override
    public void addToInventory(Actor buyer) {
        buyer.addItemToInventory(this);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);

        Actor owner = null;
        GameMap map = location.map();

        for (int x: map.getXRange()){
            for (int y: map.getYRange()){
                Actor actor = map.at(x,y).getActor();
                if(actor != null && actor.getItemInventory().contains(this)){
                    owner = actor;
                    break;

                }
            }
        }

        if(owner != null && owner.hasCapability(Status.HOSTILE_TO_ENEMY)){
            Location ownerLocation = map.locationOf(owner);
            Location targetLocation = map.locationOf(otherActor);

            for(edu.monash.fit2099.engine.positions.Exit exit : ownerLocation.getExits()){
                if(exit.getDestination().equals(targetLocation)){
                    actions.add(new AttackAction(otherActor,exit.getName(), this));
                    break;
                }
            }
        }
        return actions;
    }
}