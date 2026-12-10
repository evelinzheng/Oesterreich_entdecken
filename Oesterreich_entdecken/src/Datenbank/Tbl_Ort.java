package Datenbank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Ort;

public class Tbl_Ort
{
	private final Connection dbConnection;

	public Tbl_Ort(DbController dbController)
	{
		dbConnection = dbController.getDbConnection();
	}

	public List<Ort> selectActive() throws SQLException
	{
		String sql = "SELECT id, name, beschreibung, latitude, longitude "
				+ "FROM Ort WHERE aktiv = 1 ORDER BY name COLLATE NOCASE";
		List<Ort> locations = new ArrayList<>();
		try (PreparedStatement statement = dbConnection.prepareStatement(sql);
				ResultSet results = statement.executeQuery())
		{
			while (results.next())
			{
				locations.add(new Ort(
						results.getInt("id"),
						results.getString("name"),
						results.getString("beschreibung"),
						results.getDouble("latitude"),
						results.getDouble("longitude")));
			}
		}
		return locations;
	}
}
