package controller;

import view.Hauptfenster;

public final class SuchController
{
	public SuchController(Hauptfenster hauptfenster, FilterController filterController)
	{
		hauptfenster.setSuchaktion(filterController::filtereOrte);
	}
}
