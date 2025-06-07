package game;

public interface Gift {
    /** A short, user-friendly name. */
    String getName();

    /** Applies its trust change and recipe unlock to tm. */
    void applyTo(TrustManagerStatusEffect tm);


}
