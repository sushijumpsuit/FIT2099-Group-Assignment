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

    public Gleamheart(Actor farmer,TrustManagerStatusEffect tm) {
        super("Gleamheart", 'G', 1);

        this.tm = tm;

        addStatusEffect(tm);

        state = new CuriousState(tm);

        this.farmer=farmer;

    }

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




    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        // engine will call tick with correct signature
        tm.tick(map.locationOf(this), this);
        state = state.nextState(tm.getTrust());
        return state.getAction(this, map, this.farmer);
    }


    @Override
    public String toString() {
        return super.toString() + " (trust: " + tm.getTrust() + "%)";
    }
}
