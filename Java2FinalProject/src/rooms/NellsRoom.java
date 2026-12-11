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
				have been pinned to the walls, and a sturdy door at the east of the room leads to
				her workshop.
				""",
				"""

				You take a closer look around the room. The desk is cluttered with loose papers, 
				open books, and hastily scribbled notes. Much of the writing concerns herbs, flowers, 
				and mixtures whose purpose isn't immediately clear. The open BOOK on the 
				DESK appears well read, its pages dog-eared and marked by frequent visits.
				A faded RUG lies on the floor, its once-vibrant patterns worn dull by years of use.
				The edges are frayed, and a faint layer of dust clings stubbornly to the fabric.

				Shelves overflowing with books line one wall, while strange keepsakes and dried 
				PLANTS occupy every spare corner. At east end the room, NELL'S DOOR to her workshop 
				remains firmly shut. The common room is to the SOUTH of you.
				""");

		InteractableObject desk = new InteractableObject("DESK", """

				Nell's desk is covered with notes and sketches. One PAGE contains a list of ingredients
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
		NellsRug nellsRug = new NellsRug(this);
		InteractableObject page = new InteractableObject("PAGE", """
				
				One side contains a list of herbs, flowers, and minerals, many of which have been
				crossed out and replaced with alternatives. A note in the margin reads,
				'There must be a gentler way.'

				The other side details several failed experiments. Words such as 'clarity,'
				'recovery,' and 'side effects' appear repeatedly among the messy calculations.
				Without greater context, little of it makes sense to you.
				"""
				);

		super.addItem(desk);
		super.addItem(plants);
		super.addItem(book);
		super.addItem(nellsDoor);
		super.addItem(nellsRug);
		super.addItem(page);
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
	 * Remove the BOOK from the room description if the Player takes it
	 */
	public void removeBookFromRoomDescription()
	{
		this.setExaminationDescription("""

				You take a closer look around the room. The desk is cluttered with loose papers, 
				open books, and hastily scribbled notes. Much of the writing concerns herbs, flowers, 
				and mixtures whose purpose isn't immediately clear. 

				Shelves overflowing with books line one wall, while strange keepsakes and dried 
				PLANTS occupy every spare corner. At east end the room, NELL'S DOOR to her workshop 
				remains firmly shut. The common room is to the SOUTH of you.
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
				PLANTS occupy every spare corner. At east end the room, NELL'S DOOR to her workshop 
				remains firmly shut. The common room is to the SOUTH of you.
				""");
	}
}
