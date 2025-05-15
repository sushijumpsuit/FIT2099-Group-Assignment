// file: game/monologue/Monologue.java
package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;


import java.util.*;

/**
 * An ordered list of (Condition → lines).  getLine(...) finds
 * the first Condition that passes and returns one of its lines
 * at random.
 */
public class Monologue {
    private final List<MonologueEntry> entries;

    Monologue(List<MonologueEntry> entries) {
        this.entries = Collections.unmodifiableList(entries);
    }

    public String getLine(Actor listener, Actor speaker, GameMap map) {
        for (MonologueEntry e : entries) {
            if (e.condition.test(listener, speaker, map)) {
                List<String> lines = e.lines;
                return lines.get(new Random().nextInt(lines.size()));
            }
        }

        List<String> last = entries.get(entries.size()-1).lines;
        return last.get(new Random().nextInt(last.size()));
    }
}
