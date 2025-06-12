package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.interfaces.Growing;

public class AdaptiveWeapon extends IntrinsicWeapon {
    private final Growing owner;

    /**
     * Constructor for AdaptiveWeapon.
     *
     * @param owner The TreeGrower that owns this weapon
     */
    public AdaptiveWeapon(Growing owner, int damage, String verb, int hitRate) {
        super(damage, verb, hitRate);
        this.owner = owner;
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        // Calculate total damage including tree part bonuses
        int totalDamage = this.damage + owner.getTotalAttackBonus();

        // Use random to determine hit
        java.util.Random rand = new java.util.Random();
        if (!(rand.nextInt(100) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        target.hurt(totalDamage);
        return String.format("%s %s %s for %d damage (including %d from tree parts)",
                attacker, this.verb, target, totalDamage, owner.getTotalAttackBonus());
    }

    @Override
    public String toString() {
        return "Adaptive Weapon";
    }
}