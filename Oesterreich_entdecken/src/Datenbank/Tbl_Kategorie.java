package Datenbank;

import java.sql.Connection;
import java.sql.SQLException;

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
}
