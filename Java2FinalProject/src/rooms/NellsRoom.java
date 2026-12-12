package rooms;
import objects.*;

/**
 * Class for Nell's Room, a Room a Player can enter and interact with. This room contains the Key to open Nell's Door to her workshop and
 * a book which contains a recipe for the Tonic she needs brewed by the Player.
 */
public class NellsRoom extends Room 
{
	private Boolean hasBookBeenTaken;
	
	/**
	 * Default Constructor for superclass name and this room's description, also creates objects the Player can interact with
	 */
	public NellsRoom() 
	{
		super("Nell's Room", """

				Nell's room is larger than yours but considerably less tidy. Books, notes, and odd 
				trinkets cover nearly every available surface. Several pages of handwritten notes 
				have been pinned to the walls, and a sturdy door at the EAST of the room leads to
				her workshop. To your SOUTH is back to your Common Room.
				""",
				"""

				You take a closer look around the room. The desk is cluttered with loose papers, 
				open books, and hastily scribbled notes. Much of the writing concerns herbs, flowers, 
				and mixtures whose purpose isn't immediately clear. The open BOOK on the 
				DESK appears well read, its pages dog-eared and marked by frequent visits.
				A faded RUG lies on the floor, its once-vibrant patterns worn dull by years of use.
				The edges are frayed, and a faint layer of dust clings stubbornly to the fabric.

				Shelves overflowing with books line one wall, while strange keepsakes and dried 
				PLANTS occupy every spare corner. At the EAST end the room, NELL'S DOOR to her 
				workshop remains firmly shut. The Common Room is to the SOUTH of you.
				""");

		InteractableObject desk = new InteractableObject("DESK", """

				Nell's desk is covered with notes and sketches. There is a PAGE of notes here.
				""");
		
		InteractableObject plants = new InteractableObject("PLANTS", """

				Bundles of dried flowers and herbs hang from hooks near the window. A few species are 
				familiar. You remember your mother gathering plants from the woods and fields, then
				grinding and mixing them into poultices for everything from bee stings to poison ivy.
				Nell was far more interested in those lessons than you ever were.
				""");
		
		Page page = new Page();		
		NellsBook book = new NellsBook(this);
		NellsDoor nellsDoor = new NellsDoor();
		NellsRug nellsRug = new NellsRug(this);

		super.addItem(desk);
		super.addItem(plants);
		super.addItem(book);
		super.addItem(nellsDoor);
		super.addItem(nellsRug);
		super.addItem(page);
		
		this.hasBookBeenTaken = false;
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in " + getRoomName() + ".");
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
				PLANTS occupy every spare corner. At the EAST end the room, NELL'S DOOR to her 
				workshop remains firmly shut. The Common Room is to the SOUTH of you.
				""");
		
		setHasBookBeenTaken(true);
	}

	/**
	 * Add the BOOK from the room description if the Player drops it
	 */
	public void addBookToRoomDescription()
	{
		this.setExaminationDescription("""

				You take a closer look around the room. The desk is cluttered with loose papers, 
				open books, and hastily scribbled notes. Much of the writing concerns herbs, flowers, 
				and mixtures whose purpose isn't immediately clear. The open BOOK on the 
				DESK appears well read, its pages dog-eared and marked by frequent visits.

				Shelves overflowing with books line one wall, while strange keepsakes and dried 
				PLANTS occupy every spare corner. At the EAST end the room, NELL'S DOOR to her 
				workshop remains firmly shut. The Common Room is to the SOUTH of you.
				""");
		
		setHasBookBeenTaken(false);
	}
	
	/**
	 * Get the value for whether the book has been taken from the room
	 * @return		true if the book has been taken, otherwise false
	 */
	public Boolean getHasBookBeenTaken()
	{
		return hasBookBeenTaken;
	}
	
	/**
	 * Sets the value for whether the book has been taken from the room
	 * @param value		true if the book has been taken, otherwise false
	 */
	public void setHasBookBeenTaken(Boolean value)
	{
		// Verify value has been passed in
		if (value == null)
		{
			return;
		}
		
		this.hasBookBeenTaken = value;
	}
}
