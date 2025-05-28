package game.enums;

/**
 * Comparison operators for integer attributes.
 * @author OH QI HEN
 */
public enum Comparison {
    LESS_THAN {
        @Override public boolean comparisonTest(int actual, int threshold) { return actual < threshold; }
    },
    LESS_OR_EQUAL {
        @Override public boolean comparisonTest(int actual, int threshold) { return actual <= threshold; }
    },
    GREATER_THAN {
        @Override public boolean comparisonTest(int actual, int threshold) { return actual > threshold; }
    },
    GREATER_OR_EQUAL {
        @Override public boolean comparisonTest(int actual, int threshold) { return actual >= threshold; }
    },
    EQUAL {
        @Override public boolean comparisonTest(int actual, int threshold) { return actual == threshold; }
    };

    public abstract boolean comparisonTest(int actual, int threshold);
}
