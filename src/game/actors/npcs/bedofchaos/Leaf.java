package game.actors.npcs.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class Leaf extends TreePart{
    private static final int LEAF_ATTACK_BONUS = 1;

    private static int leaf_counter = 0;
    private static final int HEAL_AMOUNT = 5;
    /**
     * Constructor for TreePart.
     *
     */
    public Leaf() {
        super("Leaf " + ++leaf_counter, LEAF_ATTACK_BONUS);
    }

    @Override
    public String performSpecialAction(Actor boss, GameMap map) {
        boss.heal(HEAL_AMOUNT);
        return boss + " is healed by " + HEAL_AMOUNT + " HP from " + this.name;
    }

    @Override
    public TreePart grow() {
        return null;
    }
}
