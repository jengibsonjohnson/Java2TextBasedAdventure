package interfaces;

import objects.*;
import rooms.*;

/**
 * Drinkable Functional Interface, indicates the effect of a consumed/drunk item
 * 4.3 Creation and use of a custom functional interface
 */
@FunctionalInterface
public interface Drinkable
{
	/**
	 * The effect the drink has when the Player consumes it
	 * 
	 * @param player			the current Player
	 * @param currentRoom		the Player's current room
	 * @return					true if drinking was successful, otherwise false
	 */
	public Boolean getDrinkEffect(Player player, Room currentRoom);
}
