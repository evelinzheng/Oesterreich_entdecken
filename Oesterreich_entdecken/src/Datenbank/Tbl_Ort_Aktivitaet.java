package Datenbank;

import java.sql.Connection;
import java.sql.SQLException;

public final class Tbl_Ort_Aktivitaet
{
	private Tbl_Ort_Aktivitaet()
	{
	}

	public static int link(Connection connection, long ortId, long aktivitaetId) throws SQLException
	{
		return DbController.executeUpdate(connection,
				"INSERT INTO ort_aktivitaet (ort_id, aktivitaet_id) VALUES (?, ?)",
				ortId, aktivitaetId);
	}
}
