package game.actors.npcs.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Leaf tree part providing healing support to the Bed of Chaos.
 * Attack Bonus: +1 point
 * Growth: None (unable to grow a new part on top of it)
 * Special Action: Heals boss 5 HP per leaf per growth cycle
 *
 * @author Jia Qian Chow
 */
public class Leaf extends TreePart{

    /** Attack bonus per leaf (1 point) */
    private static final int LEAF_ATTACK_BONUS = 1;

    /** Static counter for naming */
    private static int leaf_counter = 0;

    /** Healing amount per leaf per growth cycle */
    private static final int HEAL_AMOUNT = 5;


    /**
     * Constructor for TreePart.
     */
    public Leaf() {
        super("Leaf " + ++leaf_counter, LEAF_ATTACK_BONUS);
    }

    /**
     * Heals owner during growth cycles.
     *
     * Triggered whenever owner grows, not just when this
     * leaf is created. All existing leaves contribute healing simultaneously
     *
     * @param owner the actor to heal (typically BedOfChaos)
     * @param map game map (unused for healing)
     * @return description of healing performed
     */
    @Override
    public String performSpecialAction(Actor owner, GameMap map) {
        owner.heal(HEAL_AMOUNT);
        return owner + " is healed by " + HEAL_AMOUNT + " HP from " + this.name;
    }

    @Override
    public TreePart grow() {
        return null;
    }
}
