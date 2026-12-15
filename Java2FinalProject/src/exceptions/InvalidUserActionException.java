package exceptions;

/**
 * Custom exception used when a player attempts an invalid action.
 */
public class InvalidUserActionException extends Exception 
{

	/**
     * Required for serialization.
     */
	private static final long serialVersionUID = 1L;

		/**
		 * Default Constructor
		 */
		public InvalidUserActionException() 
		{
			super();
		}
		
		/**
		 * Additional Constructor to handle specific error
		 * 
		 * @param e		the exception that caused this exception
		 */
		public InvalidUserActionException(Exception e) 
		{
			super(e);
		}
		
		/**
		 * Creates a new invalid user action exception with a custom message
		 * 
		 * @param message		the error message describing the invalid action
		 */
		public InvalidUserActionException(String message) 
		{
			super(message);
		}
}
