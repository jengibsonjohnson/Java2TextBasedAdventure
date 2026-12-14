package game;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Notebook 
{
	private int gameSessionId;

	/**
	 * Create the GameSession record in the database
	 * 
	 * @return gameSessionId		the unique gameSessionId for this game instance
	 */
	public int generateGameSessionId()
	{
		int gameSessionId = -1; 

		// Identify the Insert string statement
		String sql = "INSERT INTO GameSession (CreatedOn) VALUES (CURRENT_TIMESTAMP)";

		try (Connection connection = DriverManager.getConnection(GameNotebookDatabase.jdbcUrl);
				PreparedStatement pstmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS))
		{
			pstmt.executeUpdate();

			// Get the generated PetId from the insert and pass back to Dog
			try (ResultSet key = pstmt.getGeneratedKeys())
			{
				if (key.next()) 
				{
					gameSessionId = key.getInt(1);
					setGameSessionId(gameSessionId);

					//System.out.println(gameSessionId);												
				}
			}
		}
		catch (SQLException e) 
		{
			// Notify the user of an error
			System.out.println("There was an issue adding the Notes record to the database.");
			e.printStackTrace();
		}

		return gameSessionId;
	}

	/** 
	 * Sets the GameSessionId from the database
	 * 
	 * @param sessionId		the value to update the gameSessionId variable
	 */
	public void setGameSessionId(int sessionId)
	{
		this.gameSessionId = sessionId;
	}

	/**
	 * Gets the GameSessionId from the database
	 * 
	 * @return		the value of the gameSessionId
	 */
	public int getGameSessionId()
	{
		return gameSessionId;
	}

	/**
	 * Adds a New Note to the Notebook
	 * @param noteText		the note text
	 * @return				true if successful, otherwise false
	 */
	public Boolean AddNewNote(String noteText)
	{
		// Identify the Insert string statement
		String sql = "INSERT INTO GameNotebook (GameSessionId, Notes, CreatedOn, ModifiedOn) VALUES (?,?, CURRENT_TIMESTAMP,NULL)";

		try (Connection connection = DriverManager.getConnection(GameNotebookDatabase.jdbcUrl);
				PreparedStatement pstmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS))
		{
			pstmt.setInt(1, this.gameSessionId);
			pstmt.setString(2, noteText);
			pstmt.executeUpdate();
		}

		catch (SQLException e) 
		{
			// Notify the user of an error
			System.out.println("There was an issue adding the Notes record to the database.");
			e.printStackTrace();
			return false;
		}

		return true;
	}
}
