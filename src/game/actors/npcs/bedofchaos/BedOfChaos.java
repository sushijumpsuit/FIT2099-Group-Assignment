package game.actors.npcs.bedofchaos;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.actors.npcs.NPCController;
import game.actors.npcs.StandardNPCController;
import game.behaviours.AttackBehaviour;
import game.behaviours.GrowBehaviour;
import game.conditions.AlwaysCondition;
import game.conditions.SurroundingContainsActorCondition;
import game.enums.Status;
import game.interfaces.Growing;
import game.weapons.AdaptiveWeapon;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents the Bed of Chaos boss - a stationary entity that grows progressively stronger over time.
 * If an actor is nearby, it would prioritise attackAction over growAction.
 * Its growth in every tick contributes to damage power increment.
 *
 * @author Jia Qian Chow
 */
public class BedOfChaos extends Actor implements Growing {
    /** Controller that manages behaviors */
    private final NPCController controller = new StandardNPCController();

    /**
     * Collection of tree parts grown by this boss.
     * Each TreePart contributes attack bonus and may have special abilities.
     */
    private final List<TreePart> treeParts = new ArrayList<>();

    /**
     * Bed of Chaos constructor
     *
     * Initializes with:
     *  - 1000 HP and 'T' character
     *  - AdaptiveWeapon: 25 base damage, 75% hit rate, scales with tree parts
     *  - AttackBehaviour (priority 0) with SurroundingContainsActorCondition
     *  - GrowBehaviour (priority 100) with AlwaysCondition
     *
     * The priority system ensures attacking takes precedence over growing,
     * matching the requirement that boss only grows when no actors are nearby.
     */
    public BedOfChaos() {
        super("Bed of Chaos", 'T', 1000);
        this.setIntrinsicWeapon(new AdaptiveWeapon(this, 25,"smack", 75));
        controller.addController(0, new AttackBehaviour(new SurroundingContainsActorCondition()));
        controller.addController(100, new GrowBehaviour(this, new AlwaysCondition()));
    }


    /**
     * Executes the boss's turn by delegating to NPCController.
     *
     * Controller evaluates behaviors by priority:
     *  - AttackBehaviour: if any actors in surrounding locations
     *  - GrowBehaviour: if no actors nearby (AlwaysCondition satisfied)
     *
     * @param actions list of possible actions (unused)
     * @param lastAction the action performed in previous turn
     * @param map the game map
     * @param display the display interface for output
     * @return the Action to be performed this turn, or DoNothingAction as fallback
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Action action = controller.getAction(this, map);
        return (action != null) ? action : new DoNothingAction();
    }

    /**
     * Determines actions other actors can perform on this boss.
     *
     * Allows hostile actors (HOSTILE_TO_ENEMY capability) to attack
     * this boss, enabling player combat interactions.
     *
     * @param otherActor the actor that might interact with this boss
     * @param direction the direction from which interaction occurs
     * @param map the game map where interaction takes place
     * @return ActionList containing available actions for the other actor
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // If the other actor is hostile, they can attack this boss
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        return actions;
    }

    /**
     * Executes the exponential tree growth mechanics.
     *
     * Growth Process:
     * - 50% chance for boss to grow one new part (Branch or Leaf)
     * - All existing Branches simultaneously attempt to grow
     * - Each Branch has 50% chance to create Branch or Leaf
     * - Newly created Branches can grow in the same turn
     * - All Leaves heal boss (5 HP × leaf count)
     *
     * Exponential Growth Pattern example:
     * Let's say at one round BoC has 2 branches and 1 leaf in treeParts list:
     *  - BoC grows one component from itself (Branch3 or Leaf2)
     *  - add BoC's new component to newGrowth list
     *  - Loop through existing treeParts list to let each component grow:
     *      * Branch1 grows → creates new Branch4 or Leaf3
     *      * Branch2 grows → creates new Branch5 or Leaf4
     *      * Leaf1 performs healing (cannot grow)
     *  - After loop: Then: add all new grown parts in newGrowth list (Branch4, Branch5, etc.) to treeParts list
     *
     * Healing Calculation:
     * Total healing = (number of leaves) × 5 HP per growth cycle
     *
     * @param map the game map (for context-sensitive effects)
     * @return descriptive string of growth progression and healing
     */
    @Override
    public String grow(GameMap map) {
        Display display = new Display();
        Random random = new Random();

        // List to keep new-grown parts
        List<TreePart> newGrowth = new ArrayList<>();

        TreePart newPart;
        // 50% chance to grow
        if (random.nextBoolean()) {
            newPart = new Branch();
        } else {
            newPart = new Leaf();
        }
        display.println(this + " is growing...");
        display.println("It grows a " + newPart);
        newGrowth.add(newPart);
        // enable new-grown part from boss itself to perform special effect if any (e.g. healing)
        String output = newPart.performSpecialAction(this, map);
        if (output != null) {
            display.println(output);
        }

        // All existing parts grow
        for (TreePart part : treeParts) {
            TreePart grown = part.grow();
            // enable existing part to perform special effect if any (e.g. healing)
            String effectOutput = part.performSpecialAction(this, map);

            if (effectOutput != null) {
                display.println(effectOutput);
            }

            // if the existing part grows a new part
            if (grown != null) {
                display.println(part +" is growing...");
                newGrowth.add(grown);
                display.println("It grows a " + grown);

                // enable the new-grown part from existing part to perform
                // special effect if any (e.g. healing)
                String newGrownOutput = grown.performSpecialAction(this, map);

                if (newGrownOutput != null) {
                    display.println(newGrownOutput);
                }
            }
        }
        // add new-grown parts to the list
        treeParts.addAll(newGrowth);

        return "End of growth for this round. Bed of Chaos is inevitable !";
    }

    /**
     * Calculates total attack bonus from all tree parts.
     *
     * Used by AdaptiveWeapon to scale damage:
     * - Total damage = 25 (base) + getTotalAttackBonus()
     * - Branch contribution: +3 attack each
     * - Leaf contribution: +1 attack each
     *
     * @return sum of all tree part attack bonuses
     */
    @Override
    public int getTotalAttackBonus() {
        int total = 0;
        for (TreePart treePart: treeParts) {
            total += treePart.getAttackBonus();
        }
        return total;
    }
}
