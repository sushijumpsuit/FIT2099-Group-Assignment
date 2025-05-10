package game;



import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;


/** y : wanders, rot‐dies after 10 turns, can be cured. */
public class SpiritGoat extends Actor implements Curable {
    private final StandardNPCController controller = new StandardNPCController();
    private int rotTimer = 10;

    public SpiritGoat() {
        super("Spirit Goat", 'y', 50);
        addCapability(Status.CURABLE_SPIRIT);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(wb.order(), wb);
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
}
