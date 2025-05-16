package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.*;


public abstract class AbstractListenerNPC extends Actor {

    // the monologue branches
    private final List<Condition>    monCond   = new ArrayList<>();
    private final List<List<String>> monLines  = new ArrayList<>();
    private final Random  rng   = new Random();


    protected AbstractListenerNPC(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        addCapability(Ability.TALKABLE);

    }

    /** Subclasses call this in their constructor, in priority order. */
    protected void addMonologueBranch(Condition cond, String... lines) {
        Objects.requireNonNull(cond);
        monCond.add(cond);
        monLines.add(Collections.unmodifiableList(Arrays.asList(lines)));
    }



    public final String getMonologue(Actor farmer, GameMap map) {
        for (int i = 0; i < monCond.size(); i++) {
            if (monCond.get(i).test(farmer, map)) {
                List<String> opts = monLines.get(i);
                return opts.get(rng.nextInt(opts.size()));
            }
        }

        List<String> last = monLines.get(monLines.size() - 1);
        return last.get(rng.nextInt(last.size()));
    }


    public final ActionList allowableActions(Actor farmer, String dir, GameMap map) {
        ActionList list = new ActionList();

        boolean adjacent = map.locationOf(farmer).getExits().stream()
                .anyMatch(e -> e.getDestination().getActor() == this);
        if (farmer.hasCapability(Ability.LISTENER)
                && hasCapability(Ability.TALKABLE)
                && adjacent) {
            list.add(new ListenAction(this));
        }

        return list;
    }


}
