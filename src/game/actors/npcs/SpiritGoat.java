package game.actors.npcs;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;
import game.actions.AttackAction;
import game.actions.CureAction;
import game.actors.Reproduce;
import game.behaviours.ReproduceBehaviour;
import game.behaviours.WanderBehaviour;
import game.conditions.AdjacentCapabilityCondition;
import game.enums.Status;
import game.interfaces.Curable;


/** y : wanders, rot‐dies after 10 turns, can be cured. */
public class SpiritGoat extends Actor implements Curable, Reproduce {
    private final NPCController controller = new StandardNPCController();
    private int rotTimer = 10;
    private static int goatCounter = 0;

    public SpiritGoat() {
        super(("Spirit Goat " + ++goatCounter) , 'y', 50);
        addCapability(Status.CURABLE);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(999, wb);
        controller.addController(500, new ReproduceBehaviour(
                this,
                new AdjacentCapabilityCondition<>(Status.BLESSED_BY_GRACE)));
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        if (--rotTimer <= 0) {
            map.removeActor(this);
            return new DoNothingAction();
        }
        Action a = controller.getAction(this, map);
        return (a != null) ? a : new DoNothingAction();
    }

    @Override
    public String cure(Actor farmer, GameMap map, String direction) {
        rotTimer = 10;
        return "Spirit Goat’s rot has been cleansed!";
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);
       

        if (other.hasCapability(Status.TALISMAN)) {
            list.add(new CureAction(this, dir));
        }

       
        if (other.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            list.add(new AttackAction(this, dir));
        }

        return list;
    }

    @Override
    public Actor reproduce() {
        return new SpiritGoat();
    }

    @Override
    public String toString() {
        return super.toString() + " with " + rotTimer + " lives left ";
    }
}
