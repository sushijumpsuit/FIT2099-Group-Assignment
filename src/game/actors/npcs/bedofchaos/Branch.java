package game.actors.npcs.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

/**
 * Branch is tree part that can spawn more parts on top of it.
 * Attack Bonus: +3 points
 * Growth: 50% Branch, 50% Leaf
 * Special Action: None (it has no special effect like healing)
 *
 * @author Jia Qian Chow
 */
public class Branch extends TreePart {

    /** Attack bonus per branch (3 points) */
    private static final int BRANCH_ATTACK_BONUS = 3;

    /** Static counter for naming */
    private static int branchCounter = 0;

    /** Random generator for growth decisions */
    private static final Random random = new Random();

    /**
     * Constructor for TreePart.
     */
    public Branch() {
        super("Branch " + ++branchCounter , BRANCH_ATTACK_BONUS);
    }

    /**
     * Grows new tree part with equal probability.
     *
     * 50% chance each for Branch or Leaf creation,
     * as confirmed in clarification thread.
     *
     * @return new Branch or Leaf with equal probability
     */
    @Override
    public TreePart grow() {
        if (random.nextBoolean()) {
            return new Branch();
        } else {
            return new Leaf();
        }
    }
}
