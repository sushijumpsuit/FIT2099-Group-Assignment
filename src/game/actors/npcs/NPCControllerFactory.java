package game.actors.npcs;


import edu.monash.fit2099.engine.actors.Behaviour;

/**
 * Abstract factory for creating different types of NPCControllers
 *
 */

public abstract class NPCControllerFactory {

    /**
     *  Create an NPCControllerFactory with specific behaviours
     * @param behaviours List of behaviours to add to the controller
     * @return Configured controller
     */
    public abstract NPCController createController(Behaviour... behaviours);

    /**
     * Get the strategy name for this factory
     * @return strategy description
     */
    public abstract String getStrategyName();


    /**
     * Create a controller suitable for the given creature type
     * @param creatureType
     * @param behaviours
     * @return
     */
    public NPCController createForCreature(String creatureType, Behaviour... behaviours){
        NPCController c = createController(behaviours);
        // adding with creature-specific
        return c;
    }
}
