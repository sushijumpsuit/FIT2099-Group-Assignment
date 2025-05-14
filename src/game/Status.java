package game;

/**
 * Use this enum class to represent a status.
 * Example #1: if the player is sleeping, you can attack a Status.SLEEP to the player class
 * @author Riordan D. Alfredo
 */
public enum Status {
    HOSTILE_TO_ENEMY,
    TALISMAN,            // you carry the talisman
    CURABLE_BLIGHT,      // a Blight tile can be cured
    CURABLE_SPIRIT,      // a SpiritGoat can be cured
    CURABLE_SHEEP   ,
    SEED,
    PLANTABLE_SOIL,

    BLESSED_BY_GRACE,
}
