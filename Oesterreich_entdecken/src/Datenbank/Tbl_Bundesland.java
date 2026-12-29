package Datenbank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class Tbl_Bundesland
{
	private Tbl_Bundesland()
	{
	}

	public static long insert(Connection connection, String name) throws SQLException
	{
		return DbController.insert(connection,
				"INSERT INTO bundesland (name) VALUES (?) RETURNING id", name);
	}

	public static List<String> findAll(Connection connection) throws SQLException
	{
		String sql = "SELECT name FROM bundesland ORDER BY name COLLATE NOCASE";
		List<String> bundeslaender = new ArrayList<>();
		try (PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet results = statement.executeQuery())
		{
			while (results.next())
			{
				bundeslaender.add(results.getString("name"));
			}
		}
		return bundeslaender;
	}
}
