package openStreetMap;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import Datenbank.DbController;
import Datenbank.Tbl_Ort;
import model.OrtKartenEintrag;

public class _Main_openStreetMap
{
	public static void main(String[] args)
	{
		System.setProperty("http.agent", "OpenStreetMapEclipseDemo/1.0");
		Path databasePath = Path.of("oesterreich_entdecken.sqlite");
		try
		{
			if (!Files.isRegularFile(databasePath))
			{
				throw new SQLException("Datenbankdatei nicht gefunden: "
						+ databasePath.toAbsolutePath());
			}
			List<OrtKartenEintrag> orte;
			try (Connection connection = DbController.connect(databasePath.toString()))
			{
				orte = Tbl_Ort.findAktiveFuerKarte(connection);
			}
			SwingUtilities.invokeLater(() -> new MapTest(orte));
		}
		catch (SQLException | IllegalArgumentException exception)
		{
			System.err.println("Die Karten-Orte konnten nicht aus der Datenbank geladen werden: "
					+ exception.getMessage());
			SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(
					null,
					"Die Karten-Orte konnten nicht aus der Datenbank geladen werden.\n"
							+ "Bitte zuerst die Datenbank-Skripte ausführen.\n\n"
							+ exception.getMessage(),
					"Datenbankfehler",
					JOptionPane.ERROR_MESSAGE));
		}
	}
}
