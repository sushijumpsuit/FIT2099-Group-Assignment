package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Reproduce;

public class ReproduceAction extends Action {
    private final Reproduce creature;

    public ReproduceAction (Reproduce creature) {
        this.creature = creature;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        // Check surroundings for blessed entities
        Location currentLocation = map.locationOf(actor);

        Actor offspring = creature.reproduce();

        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(offspring) && !destination.containsAnActor()) {
                destination.addActor(offspring);
                return ( actor + " gives birth to "+ offspring + " !");
            }
        }
        return("no place to give birth to a new spirit goat");
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + "gives birth to its offspring.";
    }
}
