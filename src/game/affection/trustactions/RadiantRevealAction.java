package game.affection.trustactions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;


public class RadiantRevealAction extends Action {


    private final Actor farmer;
    private final boolean doHeal;
    private final Random rand = new Random();



    /**
     * Constructs the reveal action.
     *
     * @param farmer  the actor to potentially heal
     * @param doHeal  true if this turn should apply healing
     */
    public RadiantRevealAction( Actor farmer, boolean doHeal) {

        this.farmer = farmer;
        this.doHeal = doHeal;
    }


    /**
     * Executes the radiant reveal. Displays lore and possibly heals the player.
     *
     * @param receiver the actor revealing lore (Gleamheart)
     * @param map      the current game map
     * @return result description
     */
    @Override
    public String execute(Actor receiver, GameMap map) {

        String result = receiver + " radiates ancient lore.";

        // 2) Maybe heal
        if (doHeal) {
            int healAmt = 5 + rand.nextInt(6); // 5..10
            farmer.modifyAttribute(
                    BaseActorAttributes.HEALTH,
                    ActorAttributeOperations.INCREASE,
                    healAmt
            );
            result += "\n" + receiver + " emits a soothing pulse and heals " + farmer + " by " + healAmt + " HP.";
        }
        return result;
    }

    /**
     * @param actor the actor performing the action
     * @return description for the game menu
     */
    @Override
    public String menuDescription(Actor actor) {
        if (doHeal) {
            return actor + " reveals lore and emits a healing pulse.";
        } else {
            return actor + " reveals luminous lore.";
        }
    }
}
