// file: game/ground/Blight.java
package game.grounds;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Curable;
import game.actions.CureAction;
import game.enums.Status;

import java.util.List;

/** `x` : Can be cured by Talisman. */
public class Blight extends Ground implements Curable {
    public Blight() {
        super('x', "Blight");
        addCapability(Status.CURABLE);
        addCapability(Status.CURSED);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        direction = (direction.equals("")) ? "center" : direction;
        ActionList actions =  super.allowableActions(actor, location, direction);
        if (actor.hasCapability(Status.TALISMAN)) {
            actions.add(new CureAction(this, direction));
        }
        return actions;
    }

    @Override
    public String cure(Actor farmer, GameMap map, String direction) {
        List<Exit> exits = map.locationOf(farmer).getExits();

        for (Exit e: exits) {
            if (e.getName().equals(direction)) {
                e.getDestination().setGround(new Soil());
            }
        }
        return "Blight on " + direction + " has been cleansed!";
    }
}
