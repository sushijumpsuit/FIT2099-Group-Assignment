package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.actors.npcs.merchants.MerchantType;
import game.effect.ModifyAttributeEffect;
import game.effect.SpawnGoldenBeetleEffect;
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
        super(
                "DragonSlayer Greatsword",
                'D',
                70,
                "strikes",
                75,
                1500,
                // Base effect: heal the buyer by 15 HP
                new ModifyAttributeEffect(
                        BaseActorAttributes.HEALTH,
                        ActorAttributeOperations.INCREASE,
                        15
                )
        );

        // Sellen’s override: price 1500, spawn Golden Beetle
        addMerchantEffect(
                MerchantType.SELLEN,
                1500,
                new SpawnGoldenBeetleEffect()
        );

        // Kale’s override: price 1700, restore stamina +20
        addMerchantEffect(
                MerchantType.KALE,
                1700,
                new ModifyAttributeEffect(
                        BaseActorAttributes.STAMINA,
                        ActorAttributeOperations.INCREASE,
                        20
                )
        );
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
