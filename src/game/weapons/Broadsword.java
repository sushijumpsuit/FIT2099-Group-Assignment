package game.weapons;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.actors.npcs.merchants.MerchantType;
import game.effect.ModifyAttributeEffect;
import game.effect.ModifyMaxAttributeEffect;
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
        super(
                "Broadsword",
                'b',
                30,
                "slashes",
                50,
                100,
                // Base effect: heal the buyer by 10 HP
                new ModifyAttributeEffect(
                        BaseActorAttributes.HEALTH,
                        ActorAttributeOperations.INCREASE,
                        10
                )
        );
        addMerchantEffect(
                MerchantType.SELLEN,
                100,
                new ModifyMaxAttributeEffect(
                        BaseActorAttributes.HEALTH,
                        ActorAttributeOperations.INCREASE,
                        20
                )
        );
        // Kale’s override: price 150, buff max stamina +30
        addMerchantEffect(
                MerchantType.KALE,
                150,
                new ModifyMaxAttributeEffect(
                        BaseActorAttributes.STAMINA,
                        ActorAttributeOperations.INCREASE,
                        30
                )
        );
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
