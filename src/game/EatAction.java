package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class EatAction extends Action {
    private final Edible food;

    public EatAction(Edible food) {
        this.food = food;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return food.eaten(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " eats the " + food;
    }
}
