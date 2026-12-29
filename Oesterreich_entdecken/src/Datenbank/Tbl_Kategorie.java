package Datenbank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class Tbl_Kategorie
{
	private Tbl_Kategorie()
	{
	}

	public static long insert(Connection connection, String name, String pinFarbe) throws SQLException
	{
		return DbController.insert(connection,
				"INSERT INTO kategorie (name, pin_farbe) VALUES (?, ?) RETURNING id",
				name, pinFarbe);
	}

	public static List<String> findAll(Connection connection) throws SQLException
	{
		String sql = "SELECT name FROM kategorie ORDER BY name COLLATE NOCASE";
		List<String> kategorien = new ArrayList<>();
		try (PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet results = statement.executeQuery())
		{
			while (results.next())
			{
				kategorien.add(results.getString("name"));
			}
		}
		return kategorien;
	}
}
