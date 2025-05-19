package game.actors.npcs.monologues;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.conditions.Condition;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;


/**
 * Default implementation of  MonologueProvider.
 *
 * The class maintains a list of conditional branches and their associated
 * lines. When getMonologue is called, evaluates all conditions
 * in registration order, collects every matching branch’s lines into
 * a pool, and returns one at random.</p>
 * Created by : OH QI HEN
 */
public class MonologueHandler implements MonologueProvider {
    private final List<Condition<Actor>> conds  = new ArrayList<>();
    private final List<List<String>>  lines  = new ArrayList<>();
    private final Random rng   = new Random();


    /**
     *
     * @param cond  a predicate that tests the listener and map
     * @param ls one or more lines to speak if {@code cond} passes
     */
    public void addMonologueBranch(Condition<Actor> cond, String... ls) {
        Objects.requireNonNull(cond);
        conds.add(cond);
        lines.add(List.of(ls));
    }


    /**
     *
     * @param farmer the actor who triggered the monologue
     * @param map      the current game map (for contextual conditions)
     * @return a randomly chosen line from the combined pool
     * @throws IllegalStateException if no branch conditions pass
     */

    public String getMonologue(Actor farmer, GameMap map) {
        List<String> pool = new ArrayList<>();
        for (int i = 0; i < conds.size(); i++) {
            if (conds.get(i).test(farmer, map)) {
                pool.addAll(lines.get(i));
            }
        }

        if (pool.isEmpty()) {
            throw new IllegalStateException("No monologue branches matched");
        }

        // Choose one at random from the combined pool
        return pool.get(rng.nextInt(pool.size()));
    }



}
