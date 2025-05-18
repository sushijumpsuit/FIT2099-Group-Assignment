package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Egg;
import game.actors.LayEgg;

public class LayEggAction extends Action {

    private final LayEgg layEggCreature;

    public LayEggAction(LayEgg layEggCreature) {
        this.layEggCreature = layEggCreature;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);
        Egg egg = layEggCreature.layEgg();

        location.addItem(egg);
        return (layEggCreature + "lays an " + egg);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + "lays egg";
    }


}
