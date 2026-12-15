package game;

import objects.*;

/**
 * GameData class is responsible for the Player and Helper creation
 */
public class GameData 
{
	// Variables
	private Player player;
	private Helper helper;

	/** 
	 * Default constructor to create the base game data
	 * 
	 * @param player	the created Player object
	 * @param helper	the created Helper object
	 * @return			the GameData object
	 */
	public GameData (Player player, Helper helper)
	{
		this.player = player;
		this.helper = helper;
	}
	
	/**
	 * Get the Player instance
	 * 
	 * @return		the Player object
	 */
	public Player getPlayer()
	{
		return player;
	}
	
	/**
	 * Get the Helper instance
	 * 
	 * @return		the Helper instance
	 */
	public Helper getHelper()
	{
		return helper;
	}
}
