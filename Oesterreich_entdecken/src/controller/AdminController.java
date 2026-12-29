package controller;

import java.sql.SQLException;

import view.Hauptfenster;
import view.Verwaltung;

public final class AdminController
{
	private final OrtController ortController;
	private final Hauptfenster hauptfenster;

	public AdminController(OrtController ortController, Hauptfenster hauptfenster)
	{
		this.ortController = ortController;
		this.hauptfenster = hauptfenster;
		hauptfenster.setVerwaltungsaktion(this::oeffneVerwaltung);
	}

	private void oeffneVerwaltung()
	{
		try
		{
			Verwaltung verwaltung = new Verwaltung(hauptfenster, ortController.ladeAktiveOrte());
			verwaltung.setVisible(true);
		}
		catch (SQLException exception)
		{
			hauptfenster.zeigeFehler("Die Ortsverwaltung konnte nicht geladen werden.\n"
					+ exception.getMessage());
		}
	}
}
