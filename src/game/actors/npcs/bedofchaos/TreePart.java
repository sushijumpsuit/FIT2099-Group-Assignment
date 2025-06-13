package game.actors.npcs.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Abstract base class for tree parts that can be attached to the Bed of Chaos.
 * Tree parts contribute to the boss's attack power and may have special abilities.
 *
 * @author Jia Qian Chow
 */
public abstract class TreePart {
    protected final int attackBonus;
    protected final String name;

    /**
     * Constructor for TreePart.
     *
     * @param name The name of this tree part
     * @param attackBonus The attack bonus this part provides
     */
    public TreePart(String name, int attackBonus) {
        this.name = name;
        this.attackBonus = attackBonus;
    }

    /**
     * Gets the attack bonus provided by this tree part.
     *
     * @return The attack bonus
     */
    public int getAttackBonus() {
        return attackBonus;
    }

    /**
     * Gets the name of this tree part.
     *
     * @return The part name
     */
    public String getName() {
        return name;
    }

    /**
     * Performs any special actions this tree part has during the boss's turn.
     *
     * @param boss The Bed of Chaos boss
     * @param map The game map
     * @return A description of what this part did,
     *         return null by default indicating that the part has no special action
     */
    public String performSpecialAction(Actor boss, GameMap map) { return null; }

    /**
     * Creates a new tree part when this part grows.
     *
     * @return A new TreePart, or null if this part cannot grow
     */
    public abstract TreePart grow();

    @Override
    public String toString() {
        return name;
    }
}