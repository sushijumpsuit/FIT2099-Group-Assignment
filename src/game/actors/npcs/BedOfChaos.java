package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;
import game.weapons.Branch;
import java.util.Random;

public class BedOfChaos extends Actor {
    /** Controller that manages behaviors */
    private final NPCController controller = new StandardNPCController();

    private int branchCounter = 0;

    private int leafCounter = 0;

    /**
     * The constructor of the BedOfChaos class.
     */
    public BedOfChaos() {
        super("Bed of Chaos", 'T', 1000);
        this.setIntrinsicWeapon(new Branch());
        controller.addController(0, new AttackBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Random r = new Random();
        if (!(r.nextInt(100) < 50)) {
            display.println("Grow new branches");
            this.branchCounter ++;
        }
        return null;
    }
}
