package controller;

import java.sql.SQLException;
import java.util.List;

import model.DataModel;
import model.OrtKartenEintrag;

public final class OrtController
{
	private final DataModel dataModel;

	public OrtController(DataModel dataModel)
	{
		this.dataModel = dataModel;
	}

	public List<OrtKartenEintrag> sucheAktiveOrte(String suchbegriff, String bundesland, String kategorie)
			throws SQLException
	{
		return dataModel.findAktiveOrte(suchbegriff, bundesland, kategorie);
	}

	public List<OrtKartenEintrag> ladeAktiveOrte() throws SQLException
	{
		return dataModel.findAlleAktivenOrte();
	}

	public List<String> ladeBundeslaender() throws SQLException
	{
		return dataModel.findBundeslaender();
	}

	public List<String> ladeKategorien() throws SQLException
	{
		return dataModel.findKategorien();
	}
}
