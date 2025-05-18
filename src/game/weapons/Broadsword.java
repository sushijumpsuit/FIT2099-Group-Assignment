package game.weapons;

import game.actors.npcs.merchants.MerchantType;
import game.effect.PurchaseEffects;
import game.interfaces.Tradable;

public class Broadsword extends TradableWeapon {
    /**
     * Constructor.
     */
    public Broadsword() {
        super("Broadsword", 'b',30, "slashes", 50,
                100, PurchaseEffects.healBuyer(10));

        addMerchantEffect(MerchantType.SELLEN, 100, PurchaseEffects.increaseMaxHealth(20));

        addMerchantEffect(MerchantType.KALE,150, PurchaseEffects.increaseMaxStamina(30));
    }


    @Override
    public Tradable createCopy() {
        return new Broadsword();
    }
}
