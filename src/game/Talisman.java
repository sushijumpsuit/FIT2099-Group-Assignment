
// file: game/items/Talisman.java
package game;

import edu.monash.fit2099.engine.items.Item;


public class Talisman extends Item {
    public Talisman() {
        super("Talisman", 'o', true);
        addCapability(Status.TALISMAN);
    }
}
