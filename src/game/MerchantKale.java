// file: game/npc/MerchantKale.java
package game;

import game.*;
import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;

public class MerchantKale extends AbstractListenerNPC {
    private final NPCController controller =
            new StandardNPCController();

    public MerchantKale() {
        super("Merchant Kale", 'k', 200);

        addMonologueBranch(new BalanceBelowCondition(500),
                "Ah, hard times, I see. Keep your head low and your blade sharp.");

        addMonologueBranch(new InventoryEmptyCondition(),
                "Not a scrap to your name? Even a farmer should carry a trinket or two.");

        addMonologueBranch((new AdjacentCapabilityCondition(Status.CURABLE_BLIGHT)),
                "Rest by the flame when you can, friend. These lands will wear you thin.");

        addMonologueBranch(new AlwaysCondition(),
                "A merchant’s life is a lonely one. But the roads… they whisper secrets to those who listen.");

        controller.addController(0,new WanderBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Action next = controller.getAction(this, map);
        return next != null ? next : new DoNothingAction();
    }
}
