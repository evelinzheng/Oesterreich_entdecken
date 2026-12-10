package model;

import java.util.Objects;

import Datenbank.DbController;
import Datenbank.Tbl_Ort;

public class DataModel
{
	private final DbController database;
	private Tbl_Ort tOrt;

	public DataModel(DbController database)
	{
		this.database = Objects.requireNonNull(database, "database");
	}

	public Tbl_Ort tOrt()
	{
		if (tOrt == null)
		{
			tOrt = new Tbl_Ort(database);
		}
		return tOrt;
	}
}
