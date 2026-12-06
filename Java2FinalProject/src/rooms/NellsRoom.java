package rooms;
import game.*;
import objects.*;
import interfaces.*;
import enums.*;

/**
 * Class for Nell's Room, a Room a Player can enter and interact with
 */
public class NellsRoom extends Room 
{
	// Constructor for superclass name and this room's description
	public NellsRoom() 
	{
		super("Nell's Room", """
				Nell's room is larger than yours but considerably less tidy. Books, notes, and odd 
				trinkets cover nearly every available surface. Several pages of handwritten notes 
				have been pinned to the walls, and a sturdy door at the far end of the room leads 
				to her workshop.
				""",
				"""
				You take a closer look around the room. The desk is cluttered with loose papers, 
				open books, and hastily scribbled notes. Much of the writing concerns herbs, flowers, 
				and mixtures whose purpose isn't immediately clear. The open BOOK on the 
				DESK appears well read, its pages dog-eared and marked by frequent visits.

				Shelves overflowing with books line one wall, while strange keepsakes and dried 
				PLANTS occupy every spare corner. At the back of the room, NELL'S DOOR to her workship 
				remains firmly shut.
				""");

		InteractableObject desk = new InteractableObject("DESK", """
				Nell's desk is covered with notes and sketches. One page contains a list of ingredients
				with several entries crossed out, while another mentions repeated "failed attempts." 
				The meaning is unclear.
				""");
		InteractableObject plants = new InteractableObject("PLANTS", """
				Bundles of dried flowers and herbs hang from hooks near the window. A few species are 
				familiar, while others are not. You remember your mother gathering plants from the 
				woods and fields, then grinding and mixing them into poultices for everything from bee 
				stings to poison ivy. Nell was far more interested in those lessons than you ever were.
				""");
		NellsBook book = new NellsBook(this);
		NellsDoor nellsDoor = new NellsDoor();

		super.addItem(desk);
		super.addItem(plants);
		super.addItem(book);
		super.addItem(nellsDoor);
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

	/**
	 * Remove the BOOK from the room description if the Player takes it
	 */
	public void removeBookFromRoomDescription()
	{
		this.setExaminationDescription("""
				You take a closer look around the room. The desk is cluttered with loose papers, 
				open books, and hastily scribbled notes. Much of the writing concerns herbs, flowers, 
				and mixtures whose purpose isn't immediately clear. 

				Shelves overflowing with books line one wall, while strange keepsakes and dried 
				PLANTS occupy every spare corner. At the back of the room, NELL'S DOOR to her workship 
				remains firmly shut.
				""");
	}

	/**
	 * Add the BOOK from the room description if the Player takes it
	 */
	public void addBookToRoomDescription()
	{
		this.setExaminationDescription("""
				You take a closer look around the room. The desk is cluttered with loose papers, 
				open books, and hastily scribbled notes. Much of the writing concerns herbs, flowers, 
				and mixtures whose purpose isn't immediately clear. The open BOOK on the 
				DESK appears well read, its pages dog-eared and marked by frequent visits.

				Shelves overflowing with books line one wall, while strange keepsakes and dried 
				PLANTS occupy every spare corner. At the back of the room, NELL'S DOOR to her workship 
				remains firmly shut.
				""");
	}
}
