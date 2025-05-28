package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.enums.Ability;

import java.util.ArrayList;
import java.util.List;

/**
 * The FollowBehaviour Class which will follow the other actor close to the actor
 * @author Lim Teck Hong
 */
public class FollowBehaviour implements Behaviour {

    private Actor followingActor;

    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        for (Exit e : here.getExits()) {
            Actor target = e.getDestination().getActor();
            if (target != null && target.hasCapability(Ability.FOLLOWABLE)) {
                return e.getDestination()
                        .getMoveAction(actor, e.getName(), e.getHotKey());
            }
        }
        return null;
    }
}
