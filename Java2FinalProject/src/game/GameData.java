package game;

import objects.*;

public class GameData 
{
	// Variables
	private Player player;
	private Helper helper;

	/** 
	 * Default constructor to create the base game data
	 * @param player
	 * @param helper
	 */
	public GameData (Player player, Helper helper)
	{
		this.player = player;
		this.helper = helper;
	}
	
	/**
	 * Get the Player instance
	 * @return
	 */
	public Player getPlayer()
	{
		return player;
	}
	
	/**
	 * Get the Helper instance
	 * @return
	 */
	public Helper getHelper()
	{
		return helper;
	}
}
