package game.actors.npcs.merchants;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import game.interfaces.Tradable;

public interface Merchant {

    ActionList getBuyAction(Actor buyer);

    boolean canSell(Tradable item);


}
