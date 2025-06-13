package game.actors;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.affection.giftbags.GiftBagEffect;
import game.enums.Ability;
import game.utility.FancyMessage;
import game.enums.Status;
import game.weapons.BareFist;

/**
 * This is the class that representing Player and is played by the Player
 * @author Jia Qian Chow
 */
public class Player extends Actor {

    boolean spaceToFollow = false;

    /**
     * constructor
     *
     * @param name the farmer name
     * @param displayChar the character representing farmer in the game
     * @param hitPoints the farmer's health points
     */
    public Player(String name, char displayChar, int hitPoints,int giftCapacity) {
        super(name, displayChar, hitPoints);
        // Give the player 200 stamina via the attribute system:
        addAttribute(BaseActorAttributes.STAMINA, new BaseActorAttribute(200));
        // Mark the player as hostile so NPCs know they can be attacked:
        addCapability(Status.HOSTILE_TO_ENEMY);
        addCapability(Ability.CAN_EAT);
        addCapability(Ability.LISTENER);


        GiftBagEffect bag = new GiftBagEffect(this, giftCapacity);
        addStatusEffect(bag);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Always show current HP / Stamina each turn
        display.println(toString() +
                " - HP: " + getAttribute(BaseActorAttributes.HEALTH) + "/" + getAttributeMaximum(BaseActorAttributes.HEALTH)
                + ", Stamina: " + getAttribute(BaseActorAttributes.STAMINA));

        // Optionally drain 1 stamina each turn (if you still want that)
        // modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 1);

        // If the previous action enqueued a follow-up, run it
        if (lastAction.getNextAction() != null) {
            return lastAction.getNextAction();
        }

        // Otherwise show the menu of available actions
        return new Menu(actions).showMenu(this, display);
    }

    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new BareFist();
    }

    @Override
    public String unconscious(GameMap map) {
        map.removeActor(this);
        return FancyMessage.YOU_DIED;
    }
}
