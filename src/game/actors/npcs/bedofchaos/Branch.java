package game.actors.npcs.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

public class Branch extends TreePart {
    private static final int BRANCH_ATTACK_BONUS = 3;
    private static int branchCounter = 0;
    private static final Random random = new Random();

    /**
     * Constructor for TreePart.
     *
     */
    public Branch() {
        super("Branch " + ++branchCounter , BRANCH_ATTACK_BONUS);
    }

    @Override
    public String performSpecialAction(Actor boss, GameMap map) {
        return null;
    }

    @Override
    public TreePart grow() {
        // 50% chance to grow a branch, 50% chance to grow a leaf
        if (random.nextBoolean()) {
            return new Branch();
        } else {
            return new Leaf();
        }
    }
}
