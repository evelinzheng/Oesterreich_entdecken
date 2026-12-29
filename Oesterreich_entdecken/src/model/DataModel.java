package model;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import Datenbank.DbController;
import Datenbank.Tbl_Bundesland;
import Datenbank.Tbl_Kategorie;
import Datenbank.Tbl_Ort;

/**
 * Database-backed queries used by the application's controllers.
 */
public final class DataModel
{
	private final Path databasePath;

	public DataModel(Path databasePath)
	{
		this.databasePath = databasePath.toAbsolutePath().normalize();
	}

	public List<OrtKartenEintrag> findAktiveOrte(String suchbegriff, String bundesland, String kategorie)
			throws SQLException
	{
		try (Connection connection = DbController.connect(databasePath.toString()))
		{
			return Tbl_Ort.findAktiveFuerKarte(connection, suchbegriff, bundesland, kategorie);
		}
	}

	public List<OrtKartenEintrag> findAlleAktivenOrte() throws SQLException
	{
		return findAktiveOrte(null, null, null);
	}

	public List<String> findBundeslaender() throws SQLException
	{
		try (Connection connection = DbController.connect(databasePath.toString()))
		{
			return Tbl_Bundesland.findAll(connection);
		}
	}

	public List<String> findKategorien() throws SQLException
	{
		try (Connection connection = DbController.connect(databasePath.toString()))
		{
			return Tbl_Kategorie.findAll(connection);
		}
	}
}
