package game.affection.gifts;


import game.affection.TrustManagerStatusEffect;

public interface Gift {
    /** Apply this gift’s effect to the TrustManager. */
    void applyTo(TrustManagerStatusEffect tm);

    String getName();
}
