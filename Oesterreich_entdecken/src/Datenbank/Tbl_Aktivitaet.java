package Datenbank;

import java.sql.Connection;
import java.sql.SQLException;

public final class Tbl_Aktivitaet
{
	private Tbl_Aktivitaet()
	{
	}

	public static long insert(Connection connection, String name, String beschreibung) throws SQLException
	{
		return DbController.insert(connection,
				"INSERT INTO aktivitaet (name, beschreibung) VALUES (?, ?) RETURNING id",
				name, beschreibung);
	}
}
