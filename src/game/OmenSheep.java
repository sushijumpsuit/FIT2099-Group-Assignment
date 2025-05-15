package game;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;


public class OmenSheep extends Actor implements Curable, Hatchable {
    private final NPCController controller = new StandardNPCController();
    private int rotTimer = 15;
    private int gameTurn = 7;  // Lay an egg every 7 turns
    private int eggLayingCounter = 3;

    public OmenSheep() {
        super("Omen Sheep", 'm', 75);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(wb.order(), wb);
        addCapability(Status.CURABLE_SHEEP);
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
    public void hatchTo(Location currentLocation) {

        if (eggLayingCounter > 0) {
            eggLayingCounter--;
            if (eggLayingCounter == 0) {
                if (!currentLocation.containsAnActor()) {
                    currentLocation.addActor(this);
                } else {
                    for (Exit exit : currentLocation.getExits()) {
                        if (!exit.getDestination().containsAnActor()
                                && exit.getDestination().canActorEnter(this)
                        ) {
                            currentLocation.addActor(this);
                            break;
                        }
                    }
                }
                eggLayingCounter = 3;
            }
        }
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
        if (gameTurn == 7){
            this.gameTurn = 0; // Reset counter
            return(new Egg("Omen Sheep Egg", this ,10)); // Create and place an egg
        }
        else if (gameTurn < 7)
        {
            gameTurn += 1; // increase counter
        }
        return null;
    }
}
