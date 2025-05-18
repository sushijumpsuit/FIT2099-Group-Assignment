
// file: game/items/Talisman.java
package game.items;

import edu.monash.fit2099.engine.items.Item;
import game.enums.Status;


public class Talisman extends Item {
    public Talisman() {
        super("Talisman", 'o', true);
        addCapability(Status.TALISMAN);
    }
}
