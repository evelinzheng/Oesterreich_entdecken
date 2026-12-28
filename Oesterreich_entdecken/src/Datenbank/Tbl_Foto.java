package Datenbank;

import java.sql.Connection;
import java.sql.SQLException;

public final class Tbl_Foto
{
	private Tbl_Foto()
	{
	}

	public static long insert(Connection connection, long ortId, String dateipfad, String bildunterschrift)
			throws SQLException
	{
		return DbController.insert(connection,
				"INSERT INTO foto (ort_id, dateipfad, bildunterschrift) VALUES (?, ?, ?) RETURNING id",
				ortId, dateipfad, bildunterschrift);
	}
}
