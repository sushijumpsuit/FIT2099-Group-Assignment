package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.interfaces.Growing;

import java.util.Random;

/**
 * Intrinsic weapon that scales damage based on owner's growth.
 *
 * @author Jia Qian Chow
 */
 public class AdaptiveWeapon extends IntrinsicWeapon {
    /** Growing actor that owns this weapon */
    private final Growing owner;

    /**
     * Constructs adaptive weapon for growing owner.
     *
     * @param owner the Growing entity wielding this weapon
     * @param damage base damage value
     * @param verb attack verb for descriptions
     * @param hitRate hit rate percentage
     */
    public AdaptiveWeapon(Growing owner, int damage, String verb, int hitRate) {
        super(damage, verb, hitRate);
        this.owner = owner;
    }

    /**
     * Attacks with scaling damage based on total attack bonus gained by owner.
     *
     * @param attacker the attacking actor
     * @param target the target of attack
     * @param map the game map
     * @return description of attack result
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        // Calculate total damage including tree part bonuses
        int attackBonus = owner.getTotalAttackBonus();
        int totalDamage = this.damage + attackBonus;

        Random rand = new Random();
        if (!(rand.nextInt(100) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        target.hurt(totalDamage);
        return String.format("%s %s %s for %d damage (including %d from tree parts)",
                attacker, this.verb, target, totalDamage, attackBonus);
    }

    @Override
    public String toString() {
        return "Adaptive Weapon";
    }
}