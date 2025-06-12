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

    public RadiantRevealAction( Actor farmer, boolean doHeal) {

        this.farmer = farmer;
        this.doHeal = doHeal;
    }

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

    @Override
    public String menuDescription(Actor actor) {
        if (doHeal) {
            return actor + " reveals lore and emits a healing pulse.";
        } else {
            return actor + " reveals luminous lore.";
        }
    }
}
