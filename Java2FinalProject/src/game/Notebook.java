package game;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Class for the Notebook. This is where the Player can add a note, edit a note, delete a note or edit a note for their game session.
 * The Notebook was implemented using SQLite and JDBC. Database resources are managed through try-with-catch resources blocks and all
 * SQL statements are executed with Prepared Statement objects
 * 
 * 10.1 Implementation of a database with basic CRUD operations (Create, Read, Update, Delete)
 * 10.2 Proper opening and closure of a Database resource
 * 10.3 Inclusion of prepared statements if user input is used on SQL statements
 */
public class Notebook 
{
	// Identifier for this game session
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

		// Connect to the database
		try (Connection connection = DriverManager.getConnection(GameNotebookDatabase.jdbcUrl);
				PreparedStatement pstmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS))
		{
			pstmt.executeUpdate();

			// Get the generated gameSessionId from the insert and pass back to caller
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
			System.out.println("\nThere was an issue adding the Notes record to the database.");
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
	 * 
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
			System.out.println("\nThere was an issue adding the Notes record to the database.");
			e.printStackTrace();
			return false;
		}

		return true;
	}

	/**
	 * Method to allow the Player to see all their game session notes
	 * 
	 * @return 			Array List of All Notes for the game session
	 */
	public ArrayList<String> seeAllNotesForSession()
	{
		ArrayList<String> notesList = new ArrayList<>();

		String sql = """
				SELECT 
				Id,
				Notes,
				CreatedOn,
				ModifiedOn
				FROM GameNotebook
				WHERE GameSessionId = ?
				""";

		// Run the SQL Query
		try (Connection connection = DriverManager.getConnection(GameNotebookDatabase.jdbcUrl);
				PreparedStatement pstmt = connection.prepareStatement(sql))
		{
			pstmt.setInt(1, this.gameSessionId);

			try (ResultSet result = pstmt.executeQuery()) 
			{
				// Read the resultSet
				while (result.next())
				{
					int id = result.getInt("Id");
					String note = result.getString("Notes");
					String dateAdded = result.getString("CreatedOn");
					String dateModified = result.getString("ModifiedOn");

					notesList.add("#" + id + ": " + note + " (Created: " + dateAdded + ")" + " (Modified: " + dateModified + ")");
				}
			}
		}
		// This exception will catch either try blocks failing
		catch (SQLException e) 
		{
			System.out.println("\nCan't connect to database!");
			e.printStackTrace();
		}

		return notesList;
	}

	/**
	 * Deletes a note from the game session, if it exists
	 * 
	 * @param id			the ID of the Note to delete
	 */
	public void deleteNoteFromSession(int id)
	{
		String sql = """
				DELETE FROM GameNotebook
				WHERE GameSessionId = ? AND Id = ?
				""";

		// Run the SQL Query
		try (Connection connection = DriverManager.getConnection(GameNotebookDatabase.jdbcUrl);
				PreparedStatement pstmt = connection.prepareStatement(sql))
		{
			pstmt.setInt(1, this.gameSessionId);
			pstmt.setInt(2, id);

			int rowsAffected = pstmt.executeUpdate();

			// Determine what to show to the Player based on result of the delete query
			if (rowsAffected > 0)
			{
				System.out.println("\nNote deleted.");
			}
			else
			{
				System.out.println("\nNo matching note found.");
			}

		}

		// This exception will catch either try blocks failing
		catch (SQLException e) 
		{
			System.out.println("Can't connect to database!");
			e.printStackTrace();
		}

	}

	/**
	 * Updates Note text for the existing session, if that note exists
	 * 
	 * @param updateText			the new text for the existing notes
	 */
	public void updateExistingNoteInSession(String updateText, int idToUpdate)
	{
		String sql = """
				UPDATE GameNotebook
				SET Notes = ?,
				ModifiedOn = CURRENT_TIMESTAMP
				WHERE GameSessionId = ? AND Id = ?
				""";

		// Run the SQL Query
		try (Connection connection = DriverManager.getConnection(GameNotebookDatabase.jdbcUrl);
				PreparedStatement pstmt = connection.prepareStatement(sql))
		{
			pstmt.setString(1, updateText);
			pstmt.setInt(2, this.gameSessionId);
			pstmt.setInt(3, idToUpdate);

			int rowsAffected = pstmt.executeUpdate();

			// Determine what to show to the Player based on result of the delete query
			if (rowsAffected > 0)
			{
				System.out.println("\nNote updated.");
			}
			else
			{
				System.out.println("\nNo matching note found.");
			}
		}
		// This exception will catch either try blocks failing
		catch (SQLException e) 
		{
			System.out.println("Can't connect to database!");
			e.printStackTrace();
		}
	}

	/** 
	 * Displays the Notebook Menu
	 */
	public void displayMenu() 
	{
		System.out.println("""

				====== Notebook Menu ==================

				What would you like to do?

				- 1 -----> Add New Note
				- 2 -----> See All Notes
				- 3 -----> Delete A Note
				- 4 -----> Edit A Note
				- 5 -----> Export Notes for Session
				- 6 -----> Delete Exported Notes for Session
				- 7 -----> Exit

				=======================================
				""");
	}

	/**
	 * Create an export of all notes in the database, will update existing file if one already exists
	 *
	 * 9.1 Manipulation of an existing file on local machine (read in values, write to values)
	 * 9.2 Creation and deletion of a file stored locally
	 */
	public void exportNotesToFile()
	{
		ArrayList<String> exportNotes = seeAllNotesForSession();

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("NotebookExport.txt")))

		{
			writer.write("=== THE LAST RECIPE NOTEBOOK ===");
			writer.newLine();

			for (String note : exportNotes)
			{
				writer.write(note);
				writer.newLine();
			}

			System.out.println("\nNotes exported successfully.");

		}
		catch (IOException e)
		{
			System.out.println("\nError exporting notes.");
			e.printStackTrace();
		}	
	}

	/**
	 * Delete the stored export of all notes created by the exportNotesToFile() method
	 * 
	 * 9.2 Creation and deletion of a file stored locally
	 */
	public void deleteExportFile()
	{
		// Find the export file in the directory
		File exportFile = new File("NotebookExport.txt");

		// Delete the file if it exists
		if (exportFile.delete())
		{
			System.out.println("\nExport file deleted.");
		}
		else
		{
			// Inform Player if no file was found to delete
			System.out.println("\nExport file not found.");
		}
	}
}

