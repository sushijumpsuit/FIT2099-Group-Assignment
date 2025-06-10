package game.actors.npcs.bedofchaos;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.actors.npcs.NPCController;
import game.actors.npcs.StandardNPCController;
import game.behaviours.AttackBehaviour;
import game.behaviours.GrowBehaviour;
import game.conditions.AlwaysCondition;
import game.conditions.SurroundingContainsActorCondition;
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
    public String grow(GameMap map) {
        return null;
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
