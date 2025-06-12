package game.affection;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.affection.giftbags.GiftBagEffect;
import game.affection.gifts.Gift;
import game.affection.states.CuriousState;
import game.affection.states.TrustState;
import game.affection.trustactions.GiveGiftAction;


/**
 * NPC that trusts you based on gifts—pulls from *any* actor’s GiftBagEffect.
 */
public class Gleamheart extends Actor {
    private final TrustManager tm ;
    private TrustState state ;

    private Actor farmer;


    /**
     * Constructs a Gleamheart NPC with an initial trust state and a trust manager effect.
     *
     * @param farmer the player actor to interact with
     * @param tm     the trust manager status effect instance
     */
    public Gleamheart(Actor farmer,TrustManagerStatusEffect tm) {
        super("Gleamheart", 'G', 1);

        this.tm = tm;

        addStatusEffect(tm);

        state = new CuriousState(tm);

        this.farmer=farmer;

    }


    /**
     * Determines what actions the player may take when adjacent to Gleamheart,
     * primarily offering gifts from their {@link GiftBagEffect}.
     *
     * @param other     the other actor (usually the player)
     * @param direction direction of the other actor
     * @param map       the game map
     * @return a list of available actions (e.g. GiveGiftAction)
     */
    @Override
    public ActionList allowableActions(Actor other, String direction, GameMap map) {
        ActionList list = super.allowableActions(other, direction, map);
        if (other == farmer) {
            GiftBagEffect bag = GiftBagEffect.get(farmer);
            if (bag != null && bag.bagSize() > 0) {
                for (Gift gift : bag.peekAll()) {
                    list.add(new GiveGiftAction(gift, tm));
                }
            }
        }
        return list;
    }



    /**
     * Called each game turn to determine Gleamheart's next behavior based on its trust state.
     * Transitions between states, executes AI actions, and handles ticking trust decay.
     *
     * @param actions    list of other available actions
     * @param last       the last action taken
     * @param map        the current game map
     * @param display    the display for printing messages
     * @return the next action to be taken
     */
    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        // engine will call tick with correct signature
        tm.tick(map.locationOf(this), this);
        state = state.nextState(tm.getTrust());
        return state.getAction(this, map, this.farmer);
    }


    /**
     * @return string representation showing current trust level
     */
    @Override
    public String toString() {
        return super.toString() + " (trust: " + tm.getTrust() + "%)";
    }
}
