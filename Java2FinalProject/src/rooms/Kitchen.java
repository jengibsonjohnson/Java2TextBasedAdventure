package rooms;
import objects.*;

/**
 * Class for the Kitchen, a Room a Player can enter and interact with. This room contains the Hearth where the Player can
 * build a fire (with Kindling and Firewood) to create Ashes. The room also contains the Cooking Pot where the Player can
 * create the Tonic.
 */
public class Kitchen extends Room 
{
	private Boolean hasTakenRose;
	private Boolean hasTakenLily;
	private Boolean hasTakenSage;
	private Boolean hasTakenDaisy;
	private Boolean hasTakenCuttingBoard;
	private Boolean hasTakenKnife;
	private Boolean hasEatenAllBread;
	/**
	 * Default Constructor for superclass name and this room's description, creates objects for use by the Player
	 */
	public Kitchen() 
	{
		super("Kitchen", """

				You enter the Kitchen. The air smells faintly of fresh bread and woodsmoke. The 
				Common Room is to the WEST and your room is to the SOUTH.
				""",
				"""
				The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
				surrounded by several CHAIRS occupies the center of the room. A loaf of BREAD rests 
				beside a worn CUTTING BOARD and a sharp KNIFE. A vase of fresh FLOWERS brightens the 
				space. To one side, a stone HEARTH supports a blackened COOKING POT, while a set of
				fire tools hangs within easy reach.

				The Common Room is to the WEST and your room is to the SOUTH.
				""");

		InteractableObject table = new InteractableObject("TABLE", """

				A solid wooden table scarred by hundreds of meals, conversations, and daily work. 
				Despite the scratches and stains, it remains sturdy and well cared for.
				""");

		InteractableObject chairs = new InteractableObject("CHAIRS", """

				Several simple wooden chairs surround the table. Though plain, they appear comfortable 
				enough for long meals and friendly gatherings.
				""");

		CuttingBoard cuttingBoard = new CuttingBoard();
		Knife knife = new Knife();
		Bread bread = new Bread();
		Hearth hearth = new Hearth();
		Flowers flowers = new Flowers(this);	
		CookingPot cookingPot = new CookingPot();	

		super.addItem(table);
		super.addItem(chairs);
		super.addItem(knife);
		super.addItem(bread);
		super.addItem(cuttingBoard);
		super.addItem(hearth);
		super.addItem(flowers);
		super.addItem(cookingPot);

		hasTakenRose = false;
		hasTakenLily = false;
		hasTakenSage = false;
		hasTakenDaisy = false;
		hasTakenCuttingBoard = false;
		hasTakenKnife = false;
		hasEatenAllBread = false;
	}

	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in the " + getRoomName() + ".");

		if (!hasTakenCuttingBoard && !hasTakenKnife && !hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A loaf of BREAD rests 
					beside a worn CUTTING BOARD and a sharp KNIFE. A vase of fresh FLOWERS brightens the 
					space. To one side, a stone HEARTH supports a blackened COOKING POT, while a set of
					fire tools hangs within easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}
		
		if (!hasTakenCuttingBoard && hasTakenKnife && !hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A loaf of BREAD rests 
					beside a worn CUTTING BOARD. A vase of fresh FLOWERS brightens the space. To one side, 
					a stone HEARTH supports a blackened COOKING POT, while a set of fire tools hangs within 
					easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}
		
		if (!hasTakenCuttingBoard && hasTakenKnife && hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A worn CUTTING BOARD rests 
					on the TABLE. A vase of fresh FLOWERS brightens the space. To one side, a stone HEARTH 
					supports a blackened COOKING POT, while a set of fire tools hangs within easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}
		
		if (hasTakenCuttingBoard && !hasTakenKnife && hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A sharp KNIFE rests on 
					the TABLE. A vase of fresh FLOWERS brightens the space. To one side, a stone HEARTH 
					supports a blackened COOKING POT, while a set of fire tools hangs within easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}

		if (hasTakenCuttingBoard && !hasTakenKnife && !hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A loaf of BREAD rests 
					beside a sharp KNIFE. A vase of fresh FLOWERS brightens the space. To one side, a
					stone HEARTH supports a blackened COOKING POT, while a set of fire tools hangs within
					easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}
		
		if (hasTakenCuttingBoard && hasTakenKnife && !hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A loaf of BREAD rests 
					on the TABLE. A vase of fresh FLOWERS brightens the space. To one side, a stone HEARTH
					supports a blackened COOKING POT, while a set of fire tools hangs within easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}
		
		if (!hasTakenCuttingBoard && !hasTakenKnife && hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A worn CUTTING BOARD and 
					a sharp KNIFE rest on the table. A vase of fresh FLOWERS brightens the space. To one 
					side, a stone HEARTH supports a blackened COOKING POT, while a set of fire tools hangs 
					within easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}
		
		if (hasTakenCuttingBoard && hasTakenKnife && hasEatenAllBread)
		{
			this.setExaminationDescription("""

					The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
					surrounded by several CHAIRS occupies the center of the room. A vase of fresh FLOWERS 
					brightens the space. To one side, a stone HEARTH supports a blackened COOKING POT, 
					while a set of fire tools hangs within easy reach.

					The Common Room is to the WEST and your room is to the SOUTH.
					""");
		}

		System.out.println(getExaminationDescription());
	}

	/**
	 * Get if the Player has taken the Rose object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenRose()
	{
		return hasTakenRose;
	}

	/**
	 * Get if the Player has taken the Lily object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenLily()
	{
		return hasTakenLily;
	}

	/**
	 * Get if the Player has taken the Sage object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenSage()
	{
		return hasTakenSage;
	}

	/**
	 * Get if the Player has taken the Daisy object
	 * 
	 * @return 		true if has taken, otherwise false
	 */
	public Boolean getHasTakenDaisy()
	{
		return hasTakenDaisy;
	}

	/**
	 * Set if the Player has taken the Rose object 
	 * 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenRose(Boolean value)
	{
		this.hasTakenRose = value;
	}

	/**
	 * Set if the Player has taken the Lily object 
	 * 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenLily(Boolean value)
	{
		this.hasTakenLily = value;
	}

	/**
	 * Set if the Player has taken the Sage object 
	 * 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenSage(Boolean value)
	{
		this.hasTakenSage = value;
	}

	/**
	 * Set if the Player has taken the Daisy object 
	 * 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenDaisy(Boolean value)
	{
		this.hasTakenDaisy = value;
	}
	
	/**
	 * Get if the Player has taken the Cutting Board object 
	 * 
	 * @return 			true if has taken, otherwise false
	 */
	public Boolean getHasTakenCuttingBoard()
	{
		return hasTakenCuttingBoard;
	}
	
	/**
	 * Get if the Player has taken the Knife object 
	 * 
	 * @return 			true if has taken, otherwise false
	 */
	public Boolean getHasTakenKnife()
	{
		return hasTakenKnife;
	}
	
	/**
	 * Get if the Player has eaten all the Bread object 
	 * 
	 * @return 			true if has taken, otherwise false
	 */
	public Boolean getHasEatenAllBread()
	{
		return hasEatenAllBread;
	}
	
	/**
	 * Set if the Player has taken the Cutting Board object 
	 * 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenCuttingBoard(Boolean value)
	{
		this.hasTakenCuttingBoard = value;
	}
	
	/**
	 * Set if the Player has taken the Knife object 
	 * 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasTakenKnife(Boolean value)
	{
		this.hasTakenKnife = value;
	}
	
	/**
	 * Set if the Player has eaten all the Bread object 
	 * 
	 * @param value			true if has taken, otherwise false
	 */
	public void setHasEatenAllBread(Boolean value)
	{
		this.hasEatenAllBread = value;
	}
	
	
}
