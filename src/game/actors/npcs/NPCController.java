package game.actors.npcs;



import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Behaviour;

/**
 * 1→1 controller for NPC decision‐making.
 * Mirrors your UML: extends engine.Behaviour.
 * @author Jia Qian Chow
 */
public interface NPCController {
    Action getAction(Actor actor, GameMap map);

    NPCController addController(int priority, Behaviour controller);

}
