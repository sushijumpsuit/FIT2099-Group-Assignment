package game.actors.npcs.monologues;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.conditions.Condition;


/**
 * The class provides monologue lines for NPCs under various runtime conditions.
 * Created by : OH QI HEN
 */

public interface MonologueProvider {


    /**
     * Registers a branch of possible lines under a given test.
     *
     * Any time getMonologue is called, if {@code cond.test(actor, map)}
     * returns true, its associated lines will be added to the candidate pool.
     *
     * @param cond  a predicate that tests the listener and map
     * @param lines one or more lines to speak if {@code cond} passes
     */
    void addMonologueBranch(Condition<Actor> cond, String... lines);


    /**
     * Chooses one line at random from all branches whose conditions pass.
     *
     * Guaranteed to return at least one line if a condition
     * branch was added.
     *
     * @param farmer the actor who triggered the monologue
     * @param map      the current game map (for contextual conditions)
     * @return one randomly selected monologue line
     */
    String getMonologue(Actor farmer, GameMap map);


}
