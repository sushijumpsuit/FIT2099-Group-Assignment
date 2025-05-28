package game.behaviours;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import java.util.List;
import java.util.Random;

/**
 * This is the WanderBehaviour from A1 that implements Behaviour
 * @author Jia Qian Chow
 */
public class WanderBehaviour implements Behaviour {
    private final Random rand = new Random();

    @Override
    public Action getAction(Actor actor, GameMap map) {
        List<Exit> exits = map.locationOf(actor).getExits();
        if (exits.isEmpty()) return null;
        Exit e = exits.get(rand.nextInt(exits.size()));
        if (e.getDestination().canActorEnter(actor))
            return e.getDestination().getMoveAction(actor, e.getName(), e.getHotKey());
        return new DoNothingAction();
    }

}

