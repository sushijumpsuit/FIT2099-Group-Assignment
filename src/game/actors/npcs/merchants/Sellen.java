package game.actors.npcs.merchants;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;
import game.enums.Ability;
import game.interfaces.Tradable;
import game.actions.BuyAction;
import game.actions.ListenAction;
import game.behaviours.WanderBehaviour;
import game.conditions.AlwaysCondition;
import game.actors.npcs.NPCController;
import game.actors.npcs.StandardNPCController;
import game.actors.npcs.monologues.MonologueHandler;
import game.actors.npcs.monologues.MonologueProvider;
import game.weapons.Broadsword;
import game.weapons.DragonSlayerGreatsword;
import game.weapons.Katana;

import java.util.ArrayList;
import java.util.List;

public class Sellen extends Actor implements Merchant {
    private final NPCController controller =
            new StandardNPCController();

    private final MonologueProvider monologueController = new MonologueHandler();

    private List<Tradable> inventory = new ArrayList<>();

    public Sellen() {
        super("Sellen", 's', 150);
        monologueController.addMonologueBranch(
                new AlwaysCondition(),
                "The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.",
                "You sense it too, don’t you? The Glintstone hums, even now."
        );
        controller.addController(999,new WanderBehaviour());

        addCapability(Ability.TALKABLE);
        addCapability(MerchantType.SELLEN);

        inventory.add(new Broadsword());
        inventory.add(new DragonSlayerGreatsword());
        inventory.add(new Katana());
    }

    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Action next = controller.getAction(this, map);
        return next != null ? next : new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        ActionList list = super.allowableActions(other, dir, map);
        boolean adjacent = map.locationOf(other).getExits().stream()
                .anyMatch(e -> e.getDestination().getActor() == this);
        if (adjacent){
           if( other.hasCapability(Ability.LISTENER) && this.hasCapability(Ability.TALKABLE)) {
            list.add(new ListenAction(this,monologueController));
        }
           list.add(getBuyAction(other));
        }


        return list;
    }


    @Override
    public ActionList getBuyAction(Actor buyer) {
        ActionList buyActions = new ActionList();
        for (Tradable item: inventory){
            if (canSell(item)){
                buyActions.add(new BuyAction(this,item));
            }

        }

        return buyActions;
    }

    @Override
    public boolean canSell(Tradable item) {
        return item.canBeSoldBy(this);
    }
}
