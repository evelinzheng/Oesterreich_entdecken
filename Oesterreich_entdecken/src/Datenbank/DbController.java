package Datenbank;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;

/**
 * Opens the project's SQLite database and initializes its schema and starter data.
 */
public class DbController implements AutoCloseable
{
	private static final Path DEFAULT_DATABASE_PATH =
			Paths.get("data", "oesterreich_entdecken.sqlite");

	private final Connection connection;

	public DbController() throws SQLException, IOException
	{
		this(DEFAULT_DATABASE_PATH);
	}

	public DbController(Path databasePath) throws SQLException, IOException
	{
		Path absolutePath = Objects.requireNonNull(databasePath, "databasePath").toAbsolutePath();
		Path parent = absolutePath.getParent();
		if (parent != null)
		{
			Files.createDirectories(parent);
		}

		connection = DriverManager.getConnection("jdbc:sqlite:" + absolutePath);
		try
		{
			try (Statement statement = connection.createStatement())
			{
				statement.execute("PRAGMA foreign_keys = ON");
			}
			initializeSchema();
		}
		catch (SQLException | IOException exception)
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

	public Connection getDbConnection()
	{
		return connection;
	}

	public boolean isConnected() throws SQLException
	{
		return !connection.isClosed();
	}

	private void initializeSchema() throws SQLException, IOException
	{
		String schema = readSchema();
		StringBuilder statements = new StringBuilder();
		for (String line : schema.split("\\R"))
		{
			if (!line.stripLeading().startsWith("--"))
			{
				statements.append(line).append('\n');
			}
		}

		connection.setAutoCommit(false);
		try (Statement statement = connection.createStatement())
		{
			for (String sql : statements.toString().split(";"))
			{
				String trimmedSql = sql.trim();
				if (!trimmedSql.isEmpty())
				{
					statement.execute(trimmedSql);
				}
			}
			connection.commit();
		}
		catch (SQLException exception)
		{
			connection.rollback();
			throw exception;
		}
		finally
		{
			connection.setAutoCommit(true);
		}
	}

	private String readSchema() throws IOException
	{
		InputStream resource = DbController.class.getResourceAsStream("schema.sql");
		if (resource != null)
		{
			try (InputStream input = resource)
			{
				return new String(input.readAllBytes(), StandardCharsets.UTF_8);
			}
		}

		Path sourcePath = Paths.get("src", "Datenbank", "schema.sql");
		if (Files.exists(sourcePath))
		{
			return Files.readString(sourcePath, StandardCharsets.UTF_8);
		}
		throw new IOException("SQLite schema not found as a classpath resource or at " + sourcePath);
	}

	@Override
	public void close() throws SQLException
	{
		connection.close();
	}
}
