package objects;

import rooms.*;
import interfaces.*;

/**
 * Class for Nell's Alchemy Book which is an InteractableObject. This object holds the recipe for the Tonic.
 * 1.3 Use of overloaded methods and/or constructors
 */
public class NellsBook extends InteractableObject implements Takeable, Droppable, Legible, Reusable
{
	private NellsRoom nellsRoom;				// Reference to Nell's room for description updates
	private RecipePage recipePage;				// Recipe page contained within the BOOK
	private Boolean hasBeenRead;				// Tracks whether the Player has read the BOOK

	/**
	 * Default constructor
	 */
	public NellsBook()
	{
		super("BOOK", """

				The BOOK falls open to a recipe towards the middle. The pages crackle from being dampened
				and dried several times. You remember that Nell got this BOOK from Old Martha Whittle, 
				the local witch and alchemist.

				Nell desperately wanted to learn the healing arts since your parents died two years ago. Many
				times you would come home and find Nell studying these pages.	
				""");

		recipePage = new RecipePage();
		setHasBeenRead(false);
	}

	/**
	 * Overloaded Constructor with the Common Room input to tie the room to the book
	 * 
	 * @param nellsRoom		Room object
	 */
	public NellsBook(NellsRoom nellsRoom) 
	{
		this();
		
		// Check if nellsRoom exists before setting the variable
		if (nellsRoom == null)
		{
			return;
		}
		
		this.nellsRoom = nellsRoom;
	}

	/**
	 * Take the object and put in inventory
	 *  
	 *  @param currentRoom		the Player's current room
	 */
	@Override
	public void take(Room currentRoom)
	{
		// Verifying nellRoom exists before calling method
		if (nellsRoom == null)
		{
			return;
		}
		
		nellsRoom.removeBookFromRoomDescription();
	}

	/**
	 *  Drop the object and remove from inventory 
	 *  
	 *  @param currentRoom		the Player's current room
	 */
	@Override
	public void drop(Room currentRoom)
	{
		// Verifying nellRoom exists before calling method
		if (nellsRoom == null)
		{
			return;
		}
		
		nellsRoom.addBookToRoomDescription();
	}

	/**
	 *  Reads the objects and marks as read 
	 *  
	 *  @param player		the current Player
	 */
	@Override
	public void read(Player player)
	{
		if (player == null)
		{
			return;
		}
		
		System.out.println(recipePage.getText());
		setHasBeenRead(true);
		player.setHasReadNellsBook(true);
	}

	/**
	 * Checks whether the book has been read 
	 * 
	 * @return 		true if has been read, false if not been read
	 */
	@Override
	public Boolean getHasBeenRead()
	{
		return hasBeenRead;
	}
	
	/**
	 * Setting whether the Player has read Nell's book
	 * 
	 * @param value			true if has been read, otherwise false
	 */
	@Override
	public void setHasBeenRead(Boolean value) 
	{
		this.hasBeenRead = value;
	}

	/**
	 * 1.7 Use of nested classes
	 * 
	 * Represents the recipe page contained in Nell's BOOK. This class is nested because the page only exists in
	 * Nell's BOOK and is not intended to be used elsewhere within the game
	 */
	private class RecipePage
	{
		/**
		 * Text shown when the recipe page is read
		 */
		private final String text = """

				The BOOK falls open to a recipe towards the middle. The pages crackle from being dampened 
				and dried several times. You remember that Nell got this BOOK from Old Martha Whittle, 
				the local alchemist and suspected witch.

				You see Nell's hasty script in the margin for a TONIC of clarity:

				\tText calls for nightshade, but a gentler herb works better!
				\tSteep three petals of red ROSE, the pollen of white LILY
				\tThe mixture will boil violently until tempered with a pinch of ASHES.

				\tMust gather fresh FIREWOOD before attempting another batch!	
				""";

		/**
		 * Get the recipe page text
		 * 
		 * @return		the recipe contents text
		 */
		public String getText()
		{
			return text;
		}
	}
}
