package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.EatAction;
import game.actors.LayEgg;
import game.actors.npcs.NPCController;
import game.actors.npcs.OmenSheep;
import game.actors.npcs.StandardNPCController;
import game.behaviours.LayEggBehaviour;
import game.behaviours.WanderBehaviour;
import game.conditions.AlwaysCondition;
import game.conditions.ConditionEffectTrigger;
import game.conditions.TurnBasedCondition;
import game.enums.Ability;
import game.enums.Status;
import game.interfaces.Edible;
import game.interfaces.Effect;
import game.interfaces.Trigger;
import game.items.Egg;

import java.util.ArrayList;
import java.util.List;

public class GoldenBeetle extends Actor implements Edible, LayEgg {

    private final NPCController controller = new StandardNPCController();

    private final List<Trigger<Actor>> eatTriggers   = new ArrayList<>();

    public GoldenBeetle(){
        super("Golden Beetle", 'b', 25);
        WanderBehaviour wb = new WanderBehaviour();
        controller.addController(999, wb);
        controller.addController(500, new LayEggBehaviour(this, new TurnBasedCondition<>(7, true)));
        activateEatenRule();

    }

    public void activateEatenRule() {
        this.addEatRule(new ConditionEffectTrigger<>(new AlwaysCondition(), new Effect<>() {
            @Override
            public void apply(Actor eater) {
                eater.modifyAttribute(
                        BaseActorAttributes.HEALTH,
                        ActorAttributeOperations.INCREASE,
                        15
                );
                eater.addBalance(1000);
            }
        }
        ));
    }

    public void addEatRule(Trigger<Actor> t){
        eatTriggers.add(t);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Location location = map.locationOf(this);

        if (layEgg() != null) {
            location.addItem(layEgg());
        }

        Action action = controller.getAction(this, map);
        return (action != null) ? action : new DoNothingAction();
    }

    @Override
    public Egg layEgg() {

        Egg egg = new Egg("Golden Egg");

        // 1) hatch after 3 turns on the ground
        egg.addHatchRule(new ConditionEffectTrigger<>(
                new TurnBasedCondition<>(5, false),
                new Effect<>() {
                    @Override
                    public void apply(Location loc) {

                        boolean nearCursedLand = false;

                        for (Exit exit : loc.getExits()) {
                            if (!exit.getDestination().getGround().hasCapability(Status.BLESSED_BY_GRACE)
                            ) {
                                nearCursedLand = true;
                                break;
                            }
                        }

                        // inside farmer inventory

                        if (nearCursedLand && ) {
                            egg.spawnBaby(loc, new GoldenBeetle());
                        }


                    }
                }
        ));

        return egg;
    }

    @Override
    public ActionList allowableActions(Actor actor, String dir, GameMap map) {
        ActionList list = super.allowableActions(actor, dir, map);

        if (actor.hasCapability(Ability.CAN_EAT)) {
            list.add(new EatAction(this));
        }

        return list;
    }

    @Override
    public String eaten(Actor eater, GameMap map) {

        for (Trigger<Actor> t : eatTriggers) {
            if (t.test(eater, null)) {
                t.fire(eater);
                break;
            }
        }

        this.unconscious(eater, map);

        return eater + " eats " + this + " and gains " + 15 + " health as well as " + 1000 + " runes";
    }

    @Override
    public String toString(){
        return super.toString() + " which immune to time rotter. ";
    }

}
