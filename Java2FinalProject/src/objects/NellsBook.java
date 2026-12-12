package objects;

import game.*;
import rooms.*;
import interfaces.*;
import enums.*;

/**
 * Class for Nell's Alchemy BOKO which is an InteractableObject
 * 1.3 Use of overloaded methods and/or constructors
 */
public class NellsBook extends InteractableObject implements Takeable, Droppable, Legible, Usable, Reusable
{
	private String resultMessage = null;		// Message describing the result of using the BOOK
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
	 * @param commonRoom	Room object
	 */
	public NellsBook(NellsRoom nellsRoom) 
	{
		this();
		this.nellsRoom = nellsRoom;
	}

	/**
	 * Take the object and put in inventory
	 */
	@Override
	public void take()
	{
		nellsRoom.removeBookFromRoomDescription();
	}

	/**
	 *  Drop the object and remove from inventory 
	 */
	@Override
	public void drop()
	{
		nellsRoom.addBookToRoomDescription();
	}

	/**
	 *  Reads the objects and marks as read 
	 */
	@Override
	public void read(Player player)
	{
		System.out.println(recipePage.getText());
		setHasBeenRead(true);
		player.setHasReadNellsBook(true);
	}

	/**
	 * Checks whether the object has been read 
	 * 
	 * @return 		true if has been read, false if not been read
	 */
	@Override
	public Boolean getHasBeenRead()
	{
		return hasBeenRead;
	}

	/**
	 * 
	 */
	@Override
	public Boolean useItem(Player player, Room currentRoom, InteractableObject item)
	{	
		resultMessage = null;

		return true;
	}

	/** 
	 * Message presented to player when attempting to use object 
	 */
	@Override
	public String getUseMessage(Room playerCurrentRoom) 
	{
		return resultMessage;
	}

	/**
	 * 1.7 Use of nested classes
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
				the local witch and alchemist.

				You see Nell's hasty script in the margin for a TONIC of clarity:

				\tText calls for nightshade, but a gentler herb works better!
				\tSteep three petals of red ROSE, pollen of white LILY
				\tThe mixture will boil violently until tempered with a pinch of ASHES.

				\tMust gather fresh KINDLING before attempting another batch!	
				""";

		/**
		 * Get the recipe page text
		 * @return		the recipe contents
		 */
		public String getText()
		{
			return text;
		}
	}

	@Override
	public void setHasBeenRead(Boolean value) 
	{
		this.hasBeenRead = value;
	}
}
