package game.actors.npcs.monologues;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.conditions.Condition;

public interface MonologueProvider {
    /** register a branch of lines under a test */
    void addMonologueBranch(Condition<Actor> cond, String... lines);
    /** choose one of the matching lines at random */
    String getMonologue(Actor farmer, GameMap map);


}
