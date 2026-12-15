package objects;
import java.util.*;

/**
 * Class for the Inventory. Both the Player and Rooms can have an Inventory
 */
public class Inventory 
{
	/**
	 * 3.2 Use of an Array List
	 * 
	 */
	private ArrayList<InteractableObject> itemList;

	/**
	 * Default constructor
	 */
	public Inventory()
	{
		this.itemList = new ArrayList<InteractableObject>();
	}

	/**
	 * Add item to inventory
	 * 
	 * @param item		item to add
	 */
	public void addItem(InteractableObject item)
	{
		itemList.add(item);
	}

	/**
	 * Remove item from inventory
	 * 
	 * @param item		item to remove
	 */
	public void removeItem(InteractableObject item)
	{
		itemList.remove(item);
	}

	/**
	 * Get the current inventory for the Player
	 * 
	 * @return		inventory List<InteractableObject>
	 */
	public ArrayList<InteractableObject> getInventory()
	{
		return itemList;
	}

	/**
	 * Check to see if an inventory has an object
	 * 2.1 Use of lambda expressions in at least five scenarios (#1)
	 * 2.5 Valid object comparison in at least one scenario
	 * 
	 * @param name				the item to search inventory for
	 * @return					true if the item exists, otherwise false
	 */
	public Boolean getHasItem(String name) 
	{
		if (name == null)
		{
			return false;
		}

		if (searchInventory(name) != null)
		{
			return true;
		}
		else 
		{
			return false;
		}
	}

	/**
	 * Search the inventory by keyword and return the object
	 * 2.1 Use of lambda expressions in at least five scenarios (#2)
	 * 4.1 Use of a variables in lambda expression
	 * 
	 * @param name				the item to search inventory for
	 * @return					the InteractableObject that was found
	 */
	public InteractableObject searchInventory(String name)
	{
		if (name == null)
		{
			return null;
		}

		return getInventory().stream().filter(i -> i != null 
				&& i.getName() != null 
				&& i.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
	}
}
