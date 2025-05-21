package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.npcs.merchants.MerchantType;
import game.effect.PurchaseEffects;
import game.interfaces.Tradable;

/**
 * A Katana that can be purchased exclusively from Sellen.
 * Deals 50 damage with a 60% hit rate.
 * Has special effects when purchased from Sellen.
 *
 * @author Shanwu Zhang
 */
public class Katana extends TradableWeapon {
    /**
     * Constructor that initializes the Katana with its properties
     * and Sellen-specific effects.
     */
    public Katana() {
        super("Katana",'j',50, "hits", 60,
                500, PurchaseEffects.damagerBuyer(25)); // damage per hit
        addMerchantEffect(MerchantType.SELLEN,500,
                PurchaseEffects.combine(

                        PurchaseEffects.spawnSheepNearSellen(),
                        PurchaseEffects.healBuyer(10),
                        PurchaseEffects.increaseMaxStamina(20)
                ));

        // no other merchants sell Katana
    }

    /**
     * Determines if this Katana can be sold by a specific merchant.
     * Only Sellen can sell the Katana.
     *
     * @param merchant The merchant to check
     * @return true if the merchant is Sellen, false otherwise
     */
    @Override
    public boolean canBeSoldBy(Actor merchant) {
        return merchant.hasCapability(MerchantType.SELLEN);
    }

    /**
     * Creates a new instance of Katana.
     *
     * @return A new Katana instance
     */
    @Override
    public Tradable createCopy() {
        return new Katana();
    }
}
