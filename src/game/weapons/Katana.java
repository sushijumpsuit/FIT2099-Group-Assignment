package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.actors.npcs.merchants.MerchantType;
import game.effect.ModifyAttributeEffect;
import game.effect.ModifyMaxAttributeEffect;
import game.effect.PurchaseEffect;
import game.effect.SpawnOmenSheepEffect;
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
        super(
                "Katana",    // name
                'j',         // display char
                50,          // damage
                "slashes",   // verb
                60,          // hit rate (60%)
                500,         // default price (runes)
                // BASE EFFECT: hurt buyer by 25 HP immediately
                new ModifyAttributeEffect(
                        BaseActorAttributes.HEALTH,
                        ActorAttributeOperations.DECREASE,
                        25
                )
        );

        // Prepare the three “sub‐effects” that only occur when sold by SELLEN:
        PurchaseEffect heal10        = new ModifyAttributeEffect(
                BaseActorAttributes.HEALTH,
                ActorAttributeOperations.INCREASE,
                10
        );
        PurchaseEffect buffStamina20 = new ModifyMaxAttributeEffect(
                BaseActorAttributes.STAMINA,
                ActorAttributeOperations.INCREASE,
                20
        );
        PurchaseEffect spawnSheep    = new SpawnOmenSheepEffect();

        // Create a CompositePurchaseEffect that runs those three in order:
        CompositePurchaseEffect sellenOnlyEffects = new CompositePurchaseEffect(
                heal10,
                buffStamina20,
                spawnSheep
        );

        // Register that “when Sellen sells at price=500, run all three.”
        addMerchantEffect(
                MerchantType.SELLEN,
                500,
                sellenOnlyEffects
        );

        // No other merchant may sell the Katana, so we don’t add any more.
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
