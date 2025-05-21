package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.npcs.merchants.MerchantEffect;
import game.actors.npcs.merchants.MerchantType;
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
    private  Map<MerchantType, MerchantEffect> merchantEffects = new HashMap<>();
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
     * price getter
     *
     * @param merchant : The merchant selling the item
     * @return the price of the item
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
     * purchasing effect
     *
     * @param buyer  : The actor buying the item
     * @param seller : The merchant selling the item
     * @param map    : the game map
     */
    @Override
    public void applyingPurchaseEffect(Actor buyer, Actor seller, GameMap map) {
        // apply base
        baseEffect.apply(buyer, map);

        // apply merchant-specific effect
        for (MerchantType type: MerchantType.values()){
            if(seller.hasCapability(type) && merchantEffects.containsKey(type)){
                merchantEffects.get(type).applyTo(buyer,map);
                break;
            }
        }

    }

    /**
     * mark the merchants that can sell the weapon
     *
     * @param merchant : The merchant to check
     * @return true if the merchant can sell this item, fals otherwise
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

    @Override
    public abstract Tradable createCopy();

    @Override
    public void addToInventory(Actor buyer) {
        buyer.addItemToInventory(this);

    }
}
