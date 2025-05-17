package game;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;


public class OmenSheep extends Actor implements Curable, LayEgg {
    private final NPCController controller = new StandardNPCController();
    private int rotTimer = 15;
    private final int initialEggLayingCounter = 7;  // Lay an egg every 7 turns
    private int eggLayingCounter = initialEggLayingCounter;

    private static int sheepCounter = 0;

    public OmenSheep() {
        super(("Omen Sheep " + ++sheepCounter), 'm', 75);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(999, wb);
        addCapability(Status.CURABLE);
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Location location = map.locationOf(this);
        Egg egg = layEgg();
        if (egg != null) {
            location.addItem(egg);
        }

        if (--rotTimer <= 0) {
            map.removeActor(this);
            return new DoNothingAction();
        }
        Action a = controller.getAction(this, map);
        return (a != null) ? a : new DoNothingAction();
    }

    @Override
    public String cure(Actor farmer, GameMap map, String direction) {
        Location here = map.locationOf(this);
        for (Exit e : here.getExits()) {
            e.getDestination().setGround(new Inheritree());
        }
        return "Omen Sheep’s rot replaced with Inheritrees!";
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);

        if (other.hasCapability(Status.TALISMAN)) {
            list.add(new CureAction(this, dir));
        }

        // 3) If they’re hostile, offer attack:
        if (other.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            list.add(new AttackAction(this, dir));
        }
        return list;
    }

    @Override
    public Egg layEgg() {
        // Egg laying logic
        eggLayingCounter--;
        if (eggLayingCounter <= 0) {
            eggLayingCounter = initialEggLayingCounter;  // Reset counter
            // Create and place an egg
            Egg egg = new Egg("Omen Sheep Egg", 10, 0);

            egg.addHatchBranch(
                    new TurnBasedCondition(3),
                    OmenSheep::new
            );

            return egg;
        }
        return null;
    }
}
