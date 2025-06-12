package game.affection.trustactions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.affection.TrustManager;
import game.affection.giftbags.GiftBagEffect;
import game.affection.gifts.Gift;

/** Wraps one Gift offer from the Player to Gleamheart. */
public class GiveGiftAction extends Action {
    private final Gift gift;
    private final TrustManager tm;


    /**
     * Constructs a gift-giving action.
     *
     * @param gift the gift to be given
     * @param tm   the trust manager to apply effects to
     */
    public GiveGiftAction(Gift gift, TrustManager tm) {
        this.gift = gift;
        this.tm   = tm;
    }




    /**
     * Executes the action: records the gift and removes it from the player's bag.
     *
     * @param actor the actor giving the gift (usually the player)
     * @param map   the current game map
     * @return result message indicating trust gained
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        tm.recordGift(gift);

        GiftBagEffect bag = GiftBagEffect.get(actor);
        if (bag != null) {
            bag.removeGift(gift);
        }

        return String.format(
                "%s offers the %s. Gleamheart’s trust rises to %d%% and its glow warms.",
                actor, gift.getName(), tm.getTrust());
    }


    /**
     * @param actor the player actor
     * @return description for the game menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " gives "+gift.getName();
    }
}
