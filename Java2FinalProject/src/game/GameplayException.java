package game;

/**
 * Custom exception used for gameplay-related errors or unexpected game state occurs
 */
public class GameplayException extends Exception
{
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
