package game;

import java.util.List;

/** A single (Condition → lines) pair. */
class MonologueEntry {
    final Condition condition;
    final List<String> lines;
    MonologueEntry(Condition condition, List<String> lines) {
        this.condition = condition;
        this.lines     = List.copyOf(lines);
    }
}
