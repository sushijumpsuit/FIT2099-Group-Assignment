package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.npcs.merchants.MerchantType;
import game.effect.PurchaseEffects;
import game.interfaces.Tradable;

/**
 * A powerful Dragonslayer Greatsword that can be purchased from merchants.
 * Deals 70 damage with a 75% hit rate.
 * Has different effects depending on the merchant it's purchased from.
 *
 * @author Shanwu Zhang
 */
public class DragonSlayerGreatsword extends TradableWeapon {
    /**
     * Constructor that initializes the Dragonslayer Greatsword with its properties
     * and merchant-specific effects.
     */
    public DragonSlayerGreatsword() {
        super("DragonSlayer Greatsword", 'D', 70,"strikes",75,
                1500, PurchaseEffects.increaseMaxHealth(15));

        //Sellen's effect - sqpawn a Golden Beetle(implement after merge task 2 into)
        addMerchantEffect(MerchantType.SELLEN,1500,PurchaseEffects.spawnGoldenBeetle());

        //Kale's effect
        addMerchantEffect(MerchantType.KALE, 1700, PurchaseEffects.restoreStamina(20));
    }

    /**
     * Creates a new instance of DragonSlayerGreatsword.
     *
     * @return A new DragonSlayerGreatsword instance
     */
    @Override
    public Tradable createCopy() {
        return new DragonSlayerGreatsword();
    }

    @Override
    public boolean canBeSoldBy(Actor merchant) {
        return super.canBeSoldBy(merchant);
    }
}
