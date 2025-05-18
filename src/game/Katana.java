package game;

import edu.monash.fit2099.engine.actors.Actor;
import game.effect.PurchaseEffect;

public class Katana extends TradableWeapon {
    /**
     * Constructor.
     *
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

    @Override
    public boolean canBeSoldBy(Actor merchant) {
        return merchant.hasCapability(MerchantType.SELLEN);
    }

    @Override
    public Tradable createCopy() {
        return new Katana();
    }
}
