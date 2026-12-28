package Datenbank;

import java.sql.Connection;
import java.sql.SQLException;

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
}
