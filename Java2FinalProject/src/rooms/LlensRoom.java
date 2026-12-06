package rooms;
import game.*;
import objects.*;
import interfaces.*;
import enums.*;

/**
 * Class for Llen's (Player's) Room, a Room a Player can enter and interact with
 */
public class LlensRoom extends Room
{
	// Constructor for superclass name and this room's description
	public LlensRoom() 
	{
		super("Your Room", """
				
				Your bedroom is tidy and unremarkable. A neatly made bed sits against one wall, and
				a dresser occupies the opposite side of the room. Soft light filters through the 
				window, illuminating a space that would normally be comforting. It's quite chilly
				in here and you see frost creeping up the window pane.
				""",
				"""
				
				Your bedroom is modest but comfortable. A neatly made bed sits against one wall, 
				and a dresser stands opposite it. Everything appears to be in its proper place.	
				""");
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in " + getRoomName() + ".\n");
		System.out.println(getExaminationDescription());
	}

	/**
	 * Override method for what happens when a player enters the room
	 */
	@Override
	public void onEnter(Player player, GameState state)
	{

	}
}
