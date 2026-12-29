package Datenbank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Opens SQLite connections and executes parameterized database operations.
 */
public final class DbController
{
	private DbController()
	{
	}

	public static Connection connect(String databasePath) throws SQLException
	{
		if (databasePath == null || databasePath.trim().isEmpty())
		{
			throw new IllegalArgumentException("Der Datenbankpfad darf nicht leer sein.");
		}

		try
		{
			Class.forName("org.sqlite.JDBC");
		}
		catch (ClassNotFoundException exception)
		{
			throw new SQLException("Der SQLite-JDBC-Treiber fehlt im Klassenpfad.", exception);
		}

		Connection connection = DriverManager.getConnection("jdbc:sqlite:" + databasePath);
		try (Statement statement = connection.createStatement())
		{
			statement.execute("PRAGMA foreign_keys = ON");
			return connection;
		}
		catch (SQLException exception)
		{
			try
			{
				connection.close();
			}
			catch (SQLException closeException)
			{
				exception.addSuppressed(closeException);
			}
			throw exception;
		}
	}

	public static long insert(Connection connection, String sql, Object... parameters) throws SQLException
	{
		try (PreparedStatement statement = connection.prepareStatement(sql))
		{
			bind(statement, parameters);
			try (ResultSet result = statement.executeQuery())
			{
				if (!result.next())
				{
					throw new SQLException("Das INSERT hat keine ID zurückgegeben.");
				}
				long id = result.getLong(1);
				if (result.next())
				{
					throw new SQLException("Das INSERT hat mehr als eine ID zurückgegeben.");
				}
				return id;
			}
		}
	}

	public static int executeUpdate(Connection connection, String sql, Object... parameters) throws SQLException
	{
		try (PreparedStatement statement = connection.prepareStatement(sql))
		{
			bind(statement, parameters);
			return statement.executeUpdate();
		}
	}

	private static void bind(PreparedStatement statement, Object... parameters) throws SQLException
	{
		for (int index = 0; index < parameters.length; index++)
		{
			statement.setObject(index + 1, parameters[index]);
		}
	}
}
