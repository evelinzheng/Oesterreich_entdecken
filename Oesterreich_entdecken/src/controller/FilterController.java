package controller;

import java.sql.SQLException;

import view.Hauptfenster;

public final class FilterController
{
	private final OrtController ortController;
	private final Hauptfenster hauptfenster;

	public FilterController(OrtController ortController, Hauptfenster hauptfenster)
	{
		this.ortController = ortController;
		this.hauptfenster = hauptfenster;
		hauptfenster.setFilteraktion(this::filtereOrte);
	}

	public void initialisiere()
	{
		try
		{
			hauptfenster.setFilterOptionen(
					ortController.ladeBundeslaender(),
					ortController.ladeKategorien());
			filtereOrte();
		}
		catch (SQLException exception)
		{
			hauptfenster.zeigeFehler("Die Filteroptionen konnten nicht geladen werden.\n"
					+ exception.getMessage());
		}
	}

	public void filtereOrte()
	{
		try
		{
			hauptfenster.zeigeOrte(ortController.sucheAktiveOrte(
					hauptfenster.getSuchbegriff(),
					hauptfenster.getBundeslandFilter(),
					hauptfenster.getKategorieFilter()));
		}
		catch (SQLException exception)
		{
			hauptfenster.zeigeFehler("Die Orte konnten nicht gefiltert werden.\n"
					+ exception.getMessage());
		}
	}
}
