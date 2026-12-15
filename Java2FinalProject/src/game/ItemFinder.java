package game;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

import objects.InteractableObject;

/**
 * Generic utility class for finding the first item of a specific sub-type within a collection
 * of InteractableObjects without having to manually cast. Eliminates the need for manual type casting
 * 3.1 Appropriate use of a Generic Class
 * 
 * @param <T>	the sub-type of InteractableObject to search for
 */
public class ItemFinder<T extends InteractableObject>
{
	// The target class type to search for
	private final Class<T> targetType;
	
	/**
	 * Default constructor for the specified target class type
	 * 
	 * @param targetType		the class type to search for
	 */
	public ItemFinder(Class<T> targetType)
	{
		this.targetType = Objects.requireNonNull(targetType, "The targetType cannot be null.");
	}

	/**
	 * Find the first item in the given collection that matches the targetType
     * 3.1.a Use of an Upper-bounded, lower-bounded, or unbounded wildcard when using the generic class
	 * 4.4 Use of the optional type
	 * 
	 * @param items		the collection of InteractableObjects to search
	 * @return			an optional containing the first matching item (or empty optional if not found)
	 */
	public Optional<T> findFirstIn(Collection<? extends InteractableObject> items)
	{
		if (items == null)
		{
			return Optional.empty();
		}
		
		return items.stream().filter(targetType::isInstance).map(targetType::cast).findFirst();
	}

}
