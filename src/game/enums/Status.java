package game.enums;

/**
 * Use this enum class to represent a status.
 * Example #1: if the player is sleeping, you can attack a Status.SLEEP to the player class
 * @author Riordan D. Alfredo
 * modified by:
 * @author Jia Qian Chow
 * @author Lim Teck Hong
 */
public enum Status {
    HOSTILE_TO_ENEMY,
    TALISMAN,            // you carry the talisman
    CURABLE,
    SEED,
    PLANTABLE_SOIL,
    BLESSED_BY_GRACE,
    CURSED
}
