package Datenbank;

import java.sql.Connection;
import java.sql.SQLException;

public final class Tbl_Ort
{
	private Tbl_Ort()
	{
	}

	public static long insert(Connection connection, long bundeslandId, long kategorieId, String name,
			String beschreibung, String adresse, double breitengrad, double laengengrad) throws SQLException
	{
		return DbController.insert(connection,
				"INSERT INTO ort (bundesland_id, kategorie_id, name, beschreibung, adresse, breitengrad, "
						+ "laengengrad) VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id",
				bundeslandId, kategorieId, name, beschreibung, adresse, breitengrad, laengengrad);
	}
}
