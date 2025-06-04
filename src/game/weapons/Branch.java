package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import java.util.Random;

public class Branch extends IntrinsicWeapon {
    public Branch() {
        super(25, "smacks", 75);
    }

    @Override
    public String toString() {
        return "Branch";
    }
}
