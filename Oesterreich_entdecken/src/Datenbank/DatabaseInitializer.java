package Datenbank;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class DatabaseInitializer
{
	private static final String PROJECT_DIRECTORY_NAME = "Oesterreich_entdecken";
	private static final Path SCHEMA_PATH = Path.of("src", "Datenbank", "schema.sql");
	private static final Path SEED_PATH = Path.of("src", "Datenbank", "seed.sql");

	private DatabaseInitializer()
	{
	}

	public static Path findProjectDirectory() throws IOException
	{
		Path directory = Path.of("").toAbsolutePath().normalize();
		while (directory != null)
		{
			if (hasDatabaseScripts(directory))
			{
				return directory;
			}

			Path projectDirectory = directory.resolve(PROJECT_DIRECTORY_NAME);
			if (hasDatabaseScripts(projectDirectory))
			{
				return projectDirectory;
			}
			directory = directory.getParent();
		}

		throw new IOException("Der Projektordner mit den SQLite-Skripten wurde nicht gefunden.");
	}

	public static Path initialize(Path projectDirectory) throws IOException, SQLException
	{
		Path project = projectDirectory.toAbsolutePath().normalize();
		Path schemaFile = project.resolve(SCHEMA_PATH);
		Path seedFile = project.resolve(SEED_PATH);
		if (!Files.isRegularFile(schemaFile) || !Files.isRegularFile(seedFile))
		{
			throw new IOException("SQLite-Skripte fehlen im Projektordner: " + project);
		}

		Path databasePath = project.resolve("data").resolve("oesterreich_entdecken.sqlite");
		Files.createDirectories(databasePath.getParent());
		String schema = Files.readString(schemaFile, StandardCharsets.UTF_8);
		String seed = Files.readString(seedFile, StandardCharsets.UTF_8);

		try (Connection connection = DbController.connect(databasePath.toString()))
		{
			connection.setAutoCommit(false);
			try
			{
				executeScript(connection, schema);
				executeScript(connection, seed);
				connection.commit();
			}
			catch (SQLException exception)
			{
				try
				{
					connection.rollback();
				}
				catch (SQLException rollbackException)
				{
					exception.addSuppressed(rollbackException);
				}
				throw exception;
			}
		}
		return databasePath;
	}

	private static boolean hasDatabaseScripts(Path projectDirectory)
	{
		return Files.isRegularFile(projectDirectory.resolve(SCHEMA_PATH))
				&& Files.isRegularFile(projectDirectory.resolve(SEED_PATH));
	}

	private static void executeScript(Connection connection, String script) throws SQLException
	{
		try (Statement statement = connection.createStatement())
		{
			StringBuilder sql = new StringBuilder();
			boolean inString = false;
			for (int index = 0; index < script.length(); index++)
			{
				char character = script.charAt(index);
				if (character == '\'')
				{
					sql.append(character);
					if (inString && index + 1 < script.length() && script.charAt(index + 1) == '\'')
					{
						sql.append(script.charAt(++index));
					}
					else
					{
						inString = !inString;
					}
				}
				else if (character == ';' && !inString)
				{
					executeStatement(statement, sql);
				}
				else
				{
					sql.append(character);
				}
			}

			if (inString)
			{
				throw new SQLException("Ein SQLite-Skript enthält einen nicht abgeschlossenen Textwert.");
			}
			executeStatement(statement, sql);
		}
	}

	private static void executeStatement(Statement statement, StringBuilder sql) throws SQLException
	{
		String command = sql.toString().trim();
		if (!command.isEmpty())
		{
			statement.execute(command);
		}
		sql.setLength(0);
	}
}
