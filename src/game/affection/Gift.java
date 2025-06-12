package game.affection;


public interface Gift {
    /** Apply this gift’s effect to the TrustManager. */
    void applyTo(TrustManagerStatusEffect tm);

    String getName();
}
