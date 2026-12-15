package game;

/**
 * Custom exception used for gameplay-related errors
 */
public class GameplayException extends Exception
{
	 /**
     * Required for serialization.
     */
	private static final long serialVersionUID = 1L;

	/**
	 * Creates a new gameplay exception with the specified error message
	 * 
	 * @param message		the description of the gameplay error
	 */
	public GameplayException (String message)
	{
		super(message);
	}	
}
