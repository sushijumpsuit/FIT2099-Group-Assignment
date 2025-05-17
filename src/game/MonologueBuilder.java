package game;

import java.util.*;


public class MonologueBuilder {
    private final List<MonologueEntry> entries = new ArrayList<>();

    /** Add a conditional branch. */
    public MonologueBuilder when(Condition cond, String... lines) {
        entries.add(new MonologueEntry(cond, Arrays.asList(lines)));
        return this;
    }

    /** Fallback branch (always-true). */
    public MonologueBuilder otherwise(String... lines) {
        return when(Condition.always(), lines);
    }

    public Monologue build() {
        if (entries.isEmpty())
            throw new IllegalStateException("Need at least one branch");
        return new Monologue(entries);
    }
}
