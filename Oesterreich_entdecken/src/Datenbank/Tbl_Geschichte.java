package Datenbank;

import java.sql.Connection;
import java.sql.SQLException;

public final class Tbl_Geschichte
{
	private Tbl_Geschichte()
	{
	}

	public static long insert(Connection connection, long ortId, String titel, String text) throws SQLException
	{
		return DbController.insert(connection,
				"INSERT INTO geschichte (ort_id, titel, text) VALUES (?, ?, ?) RETURNING id",
				ortId, titel, text);
	}
}
