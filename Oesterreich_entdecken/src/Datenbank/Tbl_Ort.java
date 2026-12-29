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
		String sql = "SELECT DISTINCT o.id, o.name, o.beschreibung, b.name AS bundesland, "
						+ "k.name AS kategorie, k.pin_farbe, o.breitengrad, o.laengengrad, a.name AS aktivitaet "
						+ "FROM ort o "
						+ "JOIN bundesland b ON b.id = o.bundesland_id "
						+ "JOIN kategorie k ON k.id = o.kategorie_id "
						+ "LEFT JOIN ort_aktivitaet oa ON oa.ort_id = o.id "
						+ "LEFT JOIN aktivitaet a ON a.id = oa.aktivitaet_id "
						+ "WHERE o.aktiv = 1 "
						+ "ORDER BY o.name COLLATE NOCASE, a.name COLLATE NOCASE";
		Map<Long, OrtKartenEintrag.Builder> places = new LinkedHashMap<>();

		try (PreparedStatement statement = connection.prepareStatement(sql);
						ResultSet results = statement.executeQuery())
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

		List<OrtKartenEintrag> result = new ArrayList<>();
		for (OrtKartenEintrag.Builder place : places.values())
		{
			result.add(place.build());
		}
		return result;
	}
}
