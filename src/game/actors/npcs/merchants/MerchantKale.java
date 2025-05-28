package game.actors.npcs.merchants;

import edu.monash.fit2099.engine.actors.Actor;

import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;
import game.actions.AttackAction;
import game.actions.BuyAction;
import game.actions.ListenAction;
import game.behaviours.WanderBehaviour;
import game.conditions.AdjacentCapabilityCondition;
import game.conditions.AlwaysCondition;
import game.conditions.BalanceCondition;
import game.conditions.InventoryEmptyCondition;
import game.actors.npcs.NPCController;
import game.actors.npcs.StandardNPCController;
import game.actors.npcs.monologues.MonologueHandler;
import game.actors.npcs.monologues.MonologueProvider;
import game.enums.Ability;
import game.enums.Comparison;
import game.enums.Status;
import game.interfaces.Tradable;
import game.weapons.Broadsword;
import game.weapons.DragonSlayerGreatsword;


import java.util.ArrayList;
import java.util.List;

public class MerchantKale extends Actor implements Merchant {
    private final NPCController controller =
            new StandardNPCController();
    private List<Tradable> inventory = new ArrayList<>();

    private final MonologueProvider monologueController = new MonologueHandler();

    public MerchantKale() {
        super("Merchant Kale", 'k', 200);

        monologueController.addMonologueBranch( new BalanceCondition(Comparison.LESS_THAN, 500),
                "Ah, hard times, I see. Keep your head low and your blade sharp.");

        monologueController.addMonologueBranch(new InventoryEmptyCondition(),
                "Not a scrap to your name? Even a farmer should carry a trinket or two.");

        monologueController.addMonologueBranch(
                (actor, map) ->
                        new AdjacentCapabilityCondition<>(Status.CURABLE)
                                .test(map.locationOf(actor), map),
                "Rest by the flame when you can, friend. These lands will wear you thin."
        );


        monologueController.addMonologueBranch(new AlwaysCondition(),
                "A merchant’s life is a lonely one. But the roads… they whisper secrets to those who listen.");

        controller.addController(999,new WanderBehaviour());

        addCapability(Ability.TALKABLE);
        addCapability(MerchantType.KALE);
        inventory.add(new Broadsword());
        inventory.add(new DragonSlayerGreatsword());

    }


    /**
     *
     * @param actions collection of possible Actions for this Actor
     * @param last The Action this Actor took last turn. Can do interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return the chosen { Action or a DoNothingAction if none
     */
    @Override
    public Action playTurn(ActionList actions, Action last, GameMap map, Display display) {
        Action next = controller.getAction(this, map);
        return next != null ? next : new DoNothingAction();
    }

    /**
     *
     * @param other the Actor that might be performing attack
     * @param dir String representing the direction of the other Actor
     * @param map current GameMap
     * @return an ActionList containing potential actions
     */
    @Override
    public ActionList allowableActions(Actor other, String dir, GameMap map) {
        // Get existing actions from parent class
        ActionList list = super.allowableActions(other, dir, map);

        // Check if the other actor is adjacent
        boolean adjacent = map.locationOf(other).getExits().stream()
                .anyMatch(e -> e.getDestination().getActor() == this);

        if (adjacent) {
            // Add talking/listening actions (keep your existing code)
            if (other.hasCapability(Ability.LISTENER) && this.hasCapability(Ability.TALKABLE)) {
                list.add(new ListenAction(this, monologueController));
            }

            // Add buying actions (keep your existing code)
            list.add(getBuyAction(other));

            // Add attack option if the other actor has the HOSTILE_TO_ENEMY capability
            if (other.hasCapability(Status.HOSTILE_TO_ENEMY)) {
                // Add attack with intrinsic weapon
                list.add(new AttackAction(this, dir));

            }
        }

        return list;
    }


    /**
     *
     * @param buyer The actor who wants to buy items
     * @return ActionList containing BuyActions for this merchant's inventory
     */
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

    /**
     *
     * @param item The tradable item to check
     * @return a boolean value indicating that the item can be sold
     */
    @Override
    public boolean canSell(Tradable item) {
        return item.canBeSoldBy(this);
    }
}