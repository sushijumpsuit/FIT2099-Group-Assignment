package game;



import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.*;
import edu.monash.fit2099.engine.displays.Display;


/** y : wanders, rot‐dies after 10 turns, can be cured. */
public class SpiritGoat extends Actor implements Curable, EnvironmentCheckingCapable, Reproduce {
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
        // Check surroundings for blessed entities
        Location currentLocation = map.locationOf(this);

        Actor offspring = reproduce(map);
        Location placeToAdd = null;

        if (offspring != null) {
            // Find an empty adjacent location for the new goat
            for (Exit exit : currentLocation.getExits()) {
                Location destination = exit.getDestination();
                if (destination.canActorEnter(this) && !destination.containsAnActor()) {
                    display.println("A new spirit goat is born!");
                    placeToAdd = destination;
                    break;
                }
            }
            if (placeToAdd != null) { placeToAdd.addActor(offspring);}
            else {
                display.println("no place to give birth to a new spirit goat");
            }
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
    public Actor reproduce(GameMap map) {
        Location currentLocation = map.locationOf(this);

        if (surroundingsHasCapability(
                currentLocation, Status.BLESSED_BY_GRACE
        )) {
            return new SpiritGoat();
        }
        return null;
    }

    @Override
    public boolean surroundingsHasCapability(Location location, Enum<?> capability) {
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();

            // Check if ground has capability
            if (destination.getGround().hasCapability(capability)) {
                return true;
            }

            // Check if actor has capability
            Actor actor = destination.getActor();
            if (actor != null && actor.hasCapability(capability)) {
                return true;
            }

            // Check if any items have capability
            for (Item item : destination.getItems()) {
                if (item.hasCapability(capability)) {
                    return true;
                }
            }
        }
        return false;
    }
}
