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

public class BedOfChaos extends Actor implements Growing {
    /** Controller that manages behaviors */
    private final NPCController controller = new StandardNPCController();
    private final List<TreePart> treeParts = new ArrayList<>();

    /**
     * The constructor of the BedOfChaos class.
     */
    public BedOfChaos() {
        super("Bed of Chaos", 'T', 1000);
        this.setIntrinsicWeapon(new AdaptiveWeapon(this, 25,"smack", 75));
        controller.addController(0, new AttackBehaviour(new SurroundingContainsActorCondition()));
        controller.addController(100, new GrowBehaviour(this, new AlwaysCondition()));
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Action action = controller.getAction(this, map);
        return (action != null) ? action : new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // If the other actor is hostile, they can attack this boss
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        return actions;
    }


    @Override
    public String grow(GameMap map) {
        Display display = new Display();
        Random random = new Random();

        TreePart newPart;
        if (random.nextBoolean()) {
            newPart = new Branch();
        } else {
            newPart = new Leaf();
        }
        display.println(this + " is growing...");
        display.println("It grows a " + newPart);
        treeParts.add(newPart);

        List<TreePart> newGrowth = new ArrayList<>();

        for (TreePart part : treeParts) {
            TreePart grown = part.grow();
            String effectOutput = part.performSpecialAction(this, map);

            if (effectOutput != null) {
                display.println(effectOutput);
            }

            if (grown != null) {
                display.println(part +" is growing...");
                newGrowth.add(grown);
                display.println("It grows a " + grown);

                String newGrownOutput = grown.performSpecialAction(this, map);

                if (newGrownOutput != null) {
                    display.println(newGrownOutput);
                }
            }
        }
        treeParts.addAll(newGrowth);
        return "End of growth for this round. Bed of Chaos is inevitable !";
    }


    @Override
    public int getTotalAttackBonus() {
        int total = 0;
        for (TreePart treePart: treeParts) {
            total += treePart.getAttackBonus();
        }
        return total;
    }
}
