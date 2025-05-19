package game.weapons;

import game.actors.npcs.merchants.MerchantType;
import game.effect.PurchaseEffects;
import game.interfaces.Tradable;

/**
 * A broadsword that can be purchased from merchants.
 * Deals 30 damage with a 50% hit rate.
 * Has different effects depending on the merchant it's purchased from.
 *
 * @author Shanwu Zhang
 */
public class Broadsword extends TradableWeapon {
    /**
     * Constructor that initializes the broadsword with its properties
     * and merchant-specific effects.
     */
    public Broadsword() {
        super("Broadsword", 'b',30, "slashes", 50,
                100, PurchaseEffects.healBuyer(10));

        addMerchantEffect(MerchantType.SELLEN, 100, PurchaseEffects.increaseMaxHealth(20));

        addMerchantEffect(MerchantType.KALE,150, PurchaseEffects.increaseMaxStamina(30));
    }

    /**
     * Creates a new instance of Broadsword.
     *
     * @return A new Broadsword instance
     */
    @Override
    public Tradable createCopy() {
        return new Broadsword();
    }
}
