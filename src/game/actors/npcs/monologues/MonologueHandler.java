package game.actors.npcs.monologues;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.conditions.Condition;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class MonologueHandler implements MonologueProvider {
    private final List<Condition<Actor>> conds  = new ArrayList<>();
    private final List<List<String>>  lines  = new ArrayList<>();
    private final Random rng   = new Random();


    public void addMonologueBranch(Condition<Actor> cond, String... ls) {
        Objects.requireNonNull(cond);
        conds.add(cond);
        lines.add(List.of(ls));
    }



    public String getMonologue(Actor farmer, GameMap map) {
        List<String> pool = new ArrayList<>();
        for (int i = 0; i < conds.size(); i++) {
            if (conds.get(i).test(farmer, map)) {
                pool.addAll(lines.get(i));
            }
        }

        // Choose one at random from the combined pool
        return pool.get(rng.nextInt(pool.size()));
    }



}
