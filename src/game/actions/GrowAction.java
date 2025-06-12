package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Growing;

public class GrowAction extends Action {
    private final Growing growingActor;
    private final String direction;

    public GrowAction(Growing actor, String direction) {
        this.growingActor = actor;
        this.direction = direction;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return growingActor.grow(map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " make " + growingActor +" at " + direction + " grow";
    }
}
