package app;

import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import Datenbank.DatabaseInitializer;
import controller.AdminController;
import controller.FilterController;
import controller.OrtController;
import controller.SuchController;
import model.DataModel;
import view.Hauptfenster;

public final class _Main_App
{
	private _Main_App()
	{
	}

	public static void main(String[] args)
	{
		System.setProperty("http.agent", "OpenStreetMapEclipseDemo/1.0");
		try
		{
			Path projectDirectory = DatabaseInitializer.findProjectDirectory();
			Path databasePath = DatabaseInitializer.initialize(projectDirectory);
			OrtController ortController = new OrtController(new DataModel(databasePath));
			SwingUtilities.invokeLater(() -> starteHauptfenster(ortController));
		}
		catch (IOException | SQLException exception)
		{
			System.err.println("Die Anwendung konnte nicht gestartet werden: " + exception.getMessage());
			SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(
					null,
					"Die Anwendung konnte nicht gestartet werden.\n" + exception.getMessage(),
					"Startfehler",
					JOptionPane.ERROR_MESSAGE));
		}
	}

	private static void starteHauptfenster(OrtController ortController)
	{
		Hauptfenster hauptfenster = new Hauptfenster();
		FilterController filterController = new FilterController(ortController, hauptfenster);
		new SuchController(hauptfenster, filterController);
		new AdminController(ortController, hauptfenster);

		hauptfenster.setVisible(true);
		filterController.initialisiere();
	}
}
