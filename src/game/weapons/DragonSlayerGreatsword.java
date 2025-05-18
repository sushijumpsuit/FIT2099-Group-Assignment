package game.weapons;

import game.actors.npcs.merchants.MerchantType;
import game.effect.PurchaseEffects;
import game.interfaces.Tradable;

public class DragonSlayerGreatsword extends TradableWeapon {
    /**
     * Constructor.
     *
     */
    public DragonSlayerGreatsword() {
        super("DragonSlayer Greatsword", 'D', 70,"strikes",75,
                1500, PurchaseEffects.increaseMaxHealth(15));

        //Sellen's effect - sqpawn a Golden Beetle(implement after merge task 2 into)


        //Kale's effect
        addMerchantEffect(MerchantType.KALE, 1700, PurchaseEffects.restoreStamina(20));
    }


    @Override
    public Tradable createCopy() {
        return new DragonSlayerGreatsword();
    }
}
