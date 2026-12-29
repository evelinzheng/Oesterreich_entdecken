package Datenbank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import model.OrtKartenEintrag;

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

	public static List<OrtKartenEintrag> findAktiveFuerKarte(Connection connection) throws SQLException
	{
		return findAktiveFuerKarte(connection, null, null, null);
	}

	public static List<OrtKartenEintrag> findAktiveFuerKarte(Connection connection, String suchbegriff,
			String bundesland, String kategorie) throws SQLException
	{
		String sql = "SELECT DISTINCT o.id, o.name, o.beschreibung, b.name AS bundesland, "
						+ "k.name AS kategorie, k.pin_farbe, o.breitengrad, o.laengengrad, a.name AS aktivitaet "
						+ "FROM ort o "
						+ "JOIN bundesland b ON b.id = o.bundesland_id "
						+ "JOIN kategorie k ON k.id = o.kategorie_id "
						+ "LEFT JOIN ort_aktivitaet oa ON oa.ort_id = o.id "
						+ "LEFT JOIN aktivitaet a ON a.id = oa.aktivitaet_id "
						+ "WHERE o.aktiv = 1 ";
		List<Object> parameters = new ArrayList<>();
		if (suchbegriff != null && !suchbegriff.trim().isEmpty())
		{
			String muster = "%" + suchbegriff.trim() + "%";
			sql += "AND (o.name LIKE ? COLLATE NOCASE OR o.beschreibung LIKE ? COLLATE NOCASE "
					+ "OR b.name LIKE ? COLLATE NOCASE OR k.name LIKE ? COLLATE NOCASE "
					+ "OR EXISTS (SELECT 1 FROM ort_aktivitaet such_oa "
					+ "JOIN aktivitaet such_a ON such_a.id = such_oa.aktivitaet_id "
					+ "WHERE such_oa.ort_id = o.id AND such_a.name LIKE ? COLLATE NOCASE)) ";
			for (int index = 0; index < 5; index++)
			{
				parameters.add(muster);
			}
		}
		if (bundesland != null && !bundesland.trim().isEmpty())
		{
			sql += "AND b.name = ? ";
			parameters.add(bundesland.trim());
		}
		if (kategorie != null && !kategorie.trim().isEmpty())
		{
			sql += "AND k.name = ? ";
			parameters.add(kategorie.trim());
		}
		sql += "ORDER BY o.name COLLATE NOCASE, a.name COLLATE NOCASE";
		Map<Long, OrtKartenEintrag.Builder> places = new LinkedHashMap<>();

		try (PreparedStatement statement = connection.prepareStatement(sql))
		{
			for (int index = 0; index < parameters.size(); index++)
			{
				statement.setObject(index + 1, parameters.get(index));
			}
			try (ResultSet results = statement.executeQuery())
			{
				while (results.next())
				{
					long id = results.getLong("id");
					OrtKartenEintrag.Builder place = places.get(id);
					if (place == null)
					{
						place = new OrtKartenEintrag.Builder(
								id,
								results.getString("name"),
								results.getString("beschreibung"),
								results.getString("bundesland"),
								results.getString("kategorie"),
								results.getString("pin_farbe"),
								results.getDouble("breitengrad"),
								results.getDouble("laengengrad"));
						places.put(id, place);
					}
					place.addAktivitaet(results.getString("aktivitaet"));
				}
			}
		}

		List<OrtKartenEintrag> result = new ArrayList<>();
		for (OrtKartenEintrag.Builder place : places.values())
		{
			result.add(place.build());
		}
		return result;
	}
}
