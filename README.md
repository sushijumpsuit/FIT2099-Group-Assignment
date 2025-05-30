# FIT2099 Assignment (Semester 1, 2025)

```
`7MM"""YMM  `7MMF'      `7MM"""Yb. `7MM"""YMM  `7MN.   `7MF'    MMP""MM""YMM `7MMF'  `7MMF'`7MMF'`7MN.   `7MF' .g8"""bgd  
  MM    `7    MM          MM    `Yb. MM    `7    MMN.    M      P'   MM   `7   MM      MM    MM    MMN.    M .dP'     `M  
  MM   d      MM          MM     `Mb MM   d      M YMb   M           MM        MM      MM    MM    M YMb   M dM'       `  
  MMmmMM      MM          MM      MM MMmmMM      M  `MN. M           MM        MMmmmmmmMM    MM    M  `MN. M MM           
  MM   Y  ,   MM      ,   MM     ,MP MM   Y  ,   M   `MM.M           MM        MM      MM    MM    M   `MM.M MM.    `7MMF'
  MM     ,M   MM     ,M   MM    ,dP' MM     ,M   M     YMM           MM        MM      MM    MM    M     YMM `Mb.     MM  
.JMMmmmmMMM .JMMmmmmMMM .JMMmmmdP' .JMMmmmmMMM .JML.    YM         .JMML.    .JMML.  .JMML..JMML..JML.    YM   `"bmmmdPY  
```

https://docs.google.com/spreadsheets/d/1OfKtqSDgQXq-SbVNx2G9eFuogDI-nIDC5f5e7GMBy7A/edit?gid=1582995291#gid=1582995291



Scenario:

At the first blush of dawn, a tinkling laughter drifts through the forest’s mist, revealing a playful Gleamheart ,the last shard of an ancient magic, dancing just beyond your reach and whispering, “Stay close… share your light…” To earn its trust you must offer a Health Seed, a runestone shard, or even a drop of your own blood; each gift kindles its glow and slowly unlocks fragments of long-lost moonstone recipes. But beware: neglect its gentle voice, and the Gleamheart’s radiance will fade until only memory remains. As trust grows, the Gleamheart’s behavior shifts—from darting away in fear when trust is below 50%, to trailing your steps in curiosity at 50–79%, to bursting into pure radiance at 80% and above, unveiling hidden lore, gift by gift drawing you ever closer to the Valley’s secrets.

TrustManagerStatusEffect:


Type: High-level class


Extends / Implements: StatusEffect


Role & Associations:


Tracks a 0–100 trust value


Holds a 5-turn memory of gifts (List<GiftRecord> receivedGifts)


Applies decay every 10 turns


Unlocks recipes when thresholds are crossed


Key Fields & Methods:


int trust


Deque<GiftRecord> receivedGifts


int decayTimer


void recordGift(Actor giver, Gift gift)


void tick()


void changeTrust(int delta)


void unlockRecipe(String recipeName)
***************************************************************************

Gift:


Type: Interface


Extends / Implements: —


Role & Associations:


Abstracts any item the Farmer can offer


Defines how a gift affects the TrustManagerStatusEffect


Key Method:


void applyTo(TrustManagerStatusEffect tm)
******************************************************************

HealthSeed:


Type: Concrete gift item


Extends / Implements: Item, Gift


Role & Associations:


Increases trust by +30


Unlocks the “Moonlit Balm” recipe


Key Details:




applyTo(tm): calls tm.changeTrust(30) and tm.unlockRecipe("Moonlit Balm")
********************************************************************

RunestoneShard:


Type: Concrete gift item


Extends / Implements: Item, Gift


Role & Associations:


Increases trust by +20


Unlocks the “Stoneward Ward” recipe


Key Details:


applyTo(tm): calls tm.changeTrust(20) and tm.unlockRecipe("Stoneward Ward")

*********************************************************************
BloodDrop:


Type: Concrete gift item


Extends / Implements: Item, Gift


Role & Associations:


Increases trust by +10


Unlocks the “Sanguine Insight” recipe


Key Details:


applyTo(tm): calls tm.changeTrust(10) and tm.unlockRecipe("Sanguine Insight")
********************************************************************

GiveGiftAction:


Type: Lower-level class


Extends / Implements: Action


Role & Associations:


Wraps a Gift


Removes it from the Farmer’s inventory


Calls tm.recordGift(giver, gift) on the Gleamheart’s trust manager


Key Fields & Methods:


Gift gift


String execute(Actor actor, GameMap map)


String menuDescription(Actor actor)

************************************************************
TrustState:


Type: Interface


Extends / Implements: —


Role & Associations:


Encapsulates one trust-band’s behavior and transition logic


Key Methods:


TrustState nextState(int trust)


Action getAction(Actor self, GameMap map, Actor farmer)

*****************************************************
FrightenedState:


Type: Concrete state class


Implements: TrustState


Role & Associations:


Active when trust < 50


Transitions to CuriousState once trust ≥ 50


Returns SkitterAwayAction on getAction(...)


Key Details:


Constructor accepts TrustManagerStatusEffect tm


nextState(trust): trust < 50 ? this : new CuriousState(tm)


getAction(...): new SkitterAwayAction(self, farmer)

*********************************************************************
CuriousState:


Type: Concrete state class


Implements: TrustState


Role & Associations:


Active when 50 ≤ trust < 80


Transitions up or down at thresholds


Returns BeaconTrailAction on getAction(...)

************************************************************
LuminousState:


Type: Concrete state class


Implements: TrustState


Role & Associations:


Active when trust ≥ 80


Transitions back if trust falls below 80


Returns RadiantRevealAction on getAction(...)

****************************************************************
SkitterAwayAction:


Type: Thematic action


Extends / Implements: Action


Role & Associations:


Moves the Gleamheart to the farthest adjacent tile from the Farmer


Key Details:


execute(...): evaluate exits, pick farthest, actor.moveTo(...)


menuDescription(...)

**********************************************************************
BeaconTrailAction:


Type: Thematic action


Extends / Implements: Action


Role & Associations:


Drifts the Gleamheart one tile ahead of the Farmer


Leaves a fading “light trail” marker on its old tile


Key Details:


Uses simple pathfinding to step ahead


Places a LightTrailEffect at the previous location

*********************************************************************
RadiantRevealAction:


Type: Thematic action


Extends / Implements: Action


Role & Associations:


Does not move


Reveals all unlocked recipes to the player (e.g., via UI or console)


Key Details:


execute(...): calls tm.revealAllRecipes()

*************************************************************************
Gleamheart:
Type: NPC Actor subclass


Extends: Actor


Associations:


Has a TrustManagerStatusEffect tm


Responsibilities:


On spawn:


Instantiate tm, register it as a StatusEffect


Set initial state = new CuriousState(tm)


Add TALKABLE capability


playTurn(...):


tm.tick(map)


state = state.nextState(tm.getTrust());


return state.getAction(this, map, farmer);



*****************************************************************


Proposed Implementation Of Each State:

FrightenedState (trust < 50) :

Erratic Fleeing

Instead of just the usual “move to the farthest empty tile,” have it dart unpredictably: pick a random valid escape exit each turn, so it zig-zags away.


Breadcrumb Trail


As it runs, leave behind faint “phosphorescent motes” on the ground (a temporary ground decoration or StatusEffect on the tile) that the Farmer can follow back later.


Heartbeat Pulse


Occasionally play a “thumping” sound or flash the tile’s highlight to telegraph its panic—immersive feedback that it’s spooked.

**********************************************

CuriousState (50 ≤ trust < 80):

Guiding Glow


Rather than trailing directly on the Farmer’s heels, float a couple tiles ahead—pointing them toward whichever “secret” tile is nearest (e.g. an unmarked special ground, hidden path, or recipe fragment).


Point-and-Pause


Every 3–4 turns, pause and “hover” for a turn, casting a small HighlightEffect on a nearby feature (like a breakable wall or hidden item).


Flicker Morse


Encode “directional hints” by flickering rapidly on the compass cardinal that leads to the next objective—so attentive players can learn its Morse-like patterns.

***********************************************************
LuminousState (trust ≥ 80):
Illumination Aura


Surround the farmer with a temporary light radius—revealing dark corners, showing hidden runes on walls, or illuminating traps.


LoreRevealAction


Instead of moving, each turn it “sings” a snippet of Lumen lore: pop up a little lore panel or console printout and unlock a new recipe in the player’s recipe book.


Pulse-Heal


Every 5 turns, emit a soothing pulse that heals 5–10 HP or grants a short “Moonlit Shield” buff, tying back to your Moonlit Balm recipe.




[REQ3 - Approved by Mogana and Chong (30/05/2025)]





