package openStreetMap;

import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import Datenbank.DatabaseInitializer;
import Datenbank.DbController;
import Datenbank.Tbl_Ort;
import model.OrtKartenEintrag;

public class _Main_openStreetMap
{
	public static void main(String[] args)
	{
		System.setProperty("http.agent", "OpenStreetMapEclipseDemo/1.0");
		try
		{
			Path projectDirectory = DatabaseInitializer.findProjectDirectory();
			Path databasePath = DatabaseInitializer.initialize(projectDirectory);
			List<OrtKartenEintrag> orte;
			try (Connection connection = DbController.connect(databasePath.toString()))
			{
				orte = Tbl_Ort.findAktiveFuerKarte(connection);
			}
			SwingUtilities.invokeLater(() -> new MapTest(orte));
		}
		catch (IOException | SQLException | IllegalArgumentException exception)
		{
			System.err.println("Die Karten-Datenbank konnte nicht initialisiert werden: "
					+ exception.getMessage());
			SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(
					null,
					"Die Karten-Datenbank konnte nicht initialisiert werden.\n\n"
							+ exception.getMessage(),
					"Datenbankfehler",
					JOptionPane.ERROR_MESSAGE));
		}
	}
}
