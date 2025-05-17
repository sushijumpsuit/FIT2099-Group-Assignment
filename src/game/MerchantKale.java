package game;

import edu.monash.fit2099.engine.actors.Actor;

import edu.monash.fit2099.engine.actions.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;

public class MerchantKale extends Actor  {
    private final NPCController controller =
            new StandardNPCController();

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

        controller.addController(0,new WanderBehaviour());

        addCapability(Ability.TALKABLE);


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
        if (adjacent
                && other.hasCapability(Ability.LISTENER)
                && this.hasCapability(Ability.TALKABLE)) {


            list.add(new ListenAction(this,monologueController));
        }
        return list;
    }


}
