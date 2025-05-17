package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class GoldenBeetle extends Actor implements Hatchable, Edible{

    private final NPCController controller = new StandardNPCController();
    int gameTurn = 0;

    public GoldenBeetle(){
        super("Golden Beetle", 'b', 25);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(wb.order(), wb);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Location location = map.locationOf(this);

        if (layEgg() != null) {
            location.addItem(layEgg());
        }

        Action action = controller.getAction(this, map);
        return (action != null) ? action : new DoNothingAction();
    }

    @Override
    public void hatchTo(Location currentLocation) {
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
    }

    @Override
    public Egg layEgg() {

        if (gameTurn == 5){
            gameTurn = 0;
            return(new Egg("Golden Egg", this, 10));
        }
        else if (gameTurn < 5)
        {
            gameTurn += 1;
        }
        return null;
    }

    @Override
    public String eaten(Actor eater, GameMap map) {

        Location location = map.locationOf(eater);

        for (Exit exit : location.getExits()) {
            Location eaterLocation = exit.getDestination();
            if (eaterLocation == location) {
                map.removeActor(this);
                break;
            }
        }

        // Increase max health
        eater.modifyAttribute(BaseActorAttributes.HEALTH,
                ActorAttributeOperations.INCREASE, 15);

        eater.addBalance(1000);

        return eater + " eats " + this + " and gains " + 15 + " health as well as " + 1000 + " runes";
    }

}
