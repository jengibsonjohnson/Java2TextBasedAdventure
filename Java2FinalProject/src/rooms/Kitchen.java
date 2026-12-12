package rooms;
import game.*;
import objects.*;
import interfaces.*;
import enums.*;

/**
 * Class for the Kitchen, a Room a Player can enter and interact with
 */
public class Kitchen extends Room 
{
	// Constructor for superclass name and this room's description
	public Kitchen() 
	{
		super("Kitchen", """
				
				You enter the Kitchen. The air smells faintly of fresh bread and woodsmoke, with a 
				central TABLE, a cold stone HEARTH, and a vase of FLOWERS visible at a glance. The
				Common Room is to the WEST and your room is to the SOUTH.
				""",
				"""
				The Kitchen holds the faint scent of fresh bread and burning firewood. A sturdy TABLE 
				surrounded by several CHAIRS occupies the center of the room. A loaf of BREAD rests 
				beside a worn CUTTING BOARD and a sharp KNIFE. A vase of fresh FLOWERS brightens the 
				space. To one side, a stone HEARTH is unlit and swept clean. The HEARTH supports a 
				blackened COOKING POT, while a set of FIRE TOOLS hangs within easy reach.
				
				The Common Room is to the WEST and your room is to the SOUTH.
				""");
		
		InteractableObject table = new InteractableObject("TABLE", """
				
				A solid wooden table scarred by hundred of meals, conversations, and daily work. 
				Despite the scratches and stains, it remains sturdy and well cared for.
				""");
		
		InteractableObject chairs = new InteractableObject("CHAIRS", """
				
				Several simple wooden chairs surround the table. Though plain, they appear comfortable 
				enough for long meals and friendly gatherings.
				""");
		
		InteractableObject cuttingBoard = new InteractableObject("CUTTING BOARD", """
				
				A thick wooden cutting board marked by countless knife cuts. Years of use have left 
				its surface worn but functional.
				""");
		
		InteractableObject knife = new InteractableObject("KNIFE", """
				
				The blade is clean and sharp, its wooden handle worn smooth.
				""");
		
		InteractableObject bread = new Bread();
		InteractableObject hearth = new Hearth();
		InteractableObject flowers = new Flowers(this);	
		CookingPot cookingPot = new CookingPot();	
		InteractableObject firetools = new FireTools(this);
				
		super.addItem(table);
		super.addItem(chairs);
		super.addItem(knife);
		super.addItem(bread);
		super.addItem(cuttingBoard);
		super.addItem(hearth);
		super.addItem(flowers);
		super.addItem(cookingPot);
		super.addItem(firetools);
	}
	
	/**
	 * Override method for examining this room
	 */
	@Override
	public void examine()
	{
		System.out.println("\nYou are in the " + getRoomName() + ".\n");
		System.out.println(getExaminationDescription());
	}
}
