package game;

import java.util.Collection;
import java.util.Optional;

import objects.InteractableObject;

/**
 * Generic utility class for finding the first item of a specific sub-type within a collection
 * of InteractableObjects without having to manually cast 
 * 
 * @param <T>	the sub-type of InteractableObject to search for
 */
public class ItemFinder<T extends InteractableObject>
{
	private final Class<T> targetType;
	
	/**
	 * Default constructor for the specified target class type
	 * 
	 * @param targetType
	 */
	public ItemFinder(Class<T> targetType)
	{
		this.targetType = targetType;
	}

	/**
	 * Find the first item in the given collection that matches the targetType
	 * 
	 * @param items		the collection of InteractableObjects to search
	 * @return			an optional return containing the first matching item (or empty if not found)
	 */
	public Optional<T> findFirstIn(Collection<? extends InteractableObject> items)
	{
		if (items == null)
		{
			return Optional.empty();
		}
		
		return items.stream()
						.filter(targetType::isInstance)
						.map(targetType::cast)
						.findFirst();
	}

}
