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

public abstract class TradableWeapon extends WeaponItem implements Tradable {
    private  Map<MerchantType, MerchantEffect> merchantEffects = new HashMap<>();
    private PurchaseEffect baseEffect;
    private int defaultPrice;
    /**
     * Constructor.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     */
    public TradableWeapon(String name, char displayChar, int damage, String verb, int hitRate,
                          int defaultPrice, PurchaseEffect baseEffect) {
        super(name, displayChar, damage, verb, hitRate);
        this.defaultPrice = defaultPrice;
        this.baseEffect = baseEffect;
    }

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
